package minecraft.mcp;

import com.google.gson.*;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.*;
import net.minecraft.network.chat.*;
import org.lwjgl.stb.STBImageWrite;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.jsmacrosce.jsmacros.client.JsMacrosClient;
import com.jsmacrosce.jsmacros.client.api.library.impl.FKeyBind;
import com.jsmacrosce.jsmacros.core.event.impl.EventCustom;
import com.jsmacrosce.jsmacros.core.language.BaseScriptContext;
import com.jsmacrosce.jsmacros.core.language.BaseWrappedException.GuestLocation;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public final class MinecraftMcpClient {
    private static final Logger LOG = LoggerFactory.getLogger("minecraft_mcp");
    public static MinecraftMcpClient INSTANCE;
    private final String version;
    private final Path configPath;
    private ClientConfig config;
    private final Bridge.Jobs jobs = new Bridge.Jobs();
    private Bridge bridge;
    private String startupError;
    private String prelude, bootstrap;
    private boolean openSettings;

    MinecraftMcpClient(Path configDir, String version) {
        this.configPath = configDir.resolve("minecraft_mcp.json");
        this.version = version;
        INSTANCE = this;
        try {
            try (InputStream in = getClass().getResourceAsStream("/minecraft-mcp-prelude.js")) {
                prelude = new String(Objects.requireNonNull(in).readAllBytes(), StandardCharsets.UTF_8);
            }
            try (InputStream in = getClass().getResourceAsStream("/minecraft-mcp-bootstrap.js")) {
                bootstrap = new String(Objects.requireNonNull(in).readAllBytes(), StandardCharsets.UTF_8);
            }
            config = ClientConfig.load(configPath);
        } catch (Exception e) { startupError = e.getMessage(); config = new ClientConfig(); LOG.error("Could not load Minecraft MCP settings", e); }
    }
    void start() {
        if (startupError == null) try {
            bridge = new Bridge(config.bindHost(), config.port, config.token, config.autoStart, version, jobs).acceptRequests();
        } catch (IOException e) { startupError = e.getMessage(); LOG.error("Could not start Minecraft MCP listener", e); }
    }
    void tick(boolean settingsPressed) {
        if (settingsPressed || openSettings) {
            openSettings = false;
            ClientPlatform.setScreen(new SettingsScreen(ClientPlatform.screen(), this));
        }
        if (bridge == null) return;
        for (int i = 0; i < 4; i++) {
            Bridge.Request request = bridge.poll();
            if (request == null) break;
            handle(request);
        }
    }
    <S> void registerCommands(CommandDispatcher<S> dispatcher) {
        dispatcher.register(LiteralArgumentBuilder.<S>literal("mcp")
            .executes(c -> reportStatus())
            .then(LiteralArgumentBuilder.<S>literal("status").executes(c -> reportStatus()))
            .then(LiteralArgumentBuilder.<S>literal("config").executes(c -> { openSettings = true; return 1; }))
            .then(LiteralArgumentBuilder.<S>literal("start").executes(c -> { setEnabled(true); return reportStatus(); }))
            .then(LiteralArgumentBuilder.<S>literal("stop").executes(c -> { setEnabled(false); return reportStatus(); })));
    }
    public ClientConfig config() { return config.copy(); }
    public boolean enabled() { return bridge != null && bridge.isEnabled(); }
    public String connectionStatus() { return bridge == null ? "Not listening: " + startupError : config.bindHost() + ":" + config.port + " — " + (enabled() ? "Agent enabled" : "Player control"); }
    public void setEnabled(boolean enabled) { if (bridge != null) bridge.setEnabled(enabled); if (!enabled) stopAll(); }
    public void apply(ClientConfig next) throws IOException {
        next.validate();
        boolean enabled = bridge == null ? next.autoStart : bridge.isEnabled();
        boolean rebind = bridge == null || next.port != config.port || next.allowRemote != config.allowRemote;
        // A wildcard and loopback listener cannot share the same port. Release it
        // before changing scope; restore the old listener if binding or saving fails.
        boolean released = bridge != null && next.port == config.port && next.allowRemote != config.allowRemote;
        if (released) { bridge.close(); bridge = null; }
        Bridge replacement = null;
        try {
            if (rebind) replacement = new Bridge(next.bindHost(), next.port, next.token, enabled, version, jobs);
            next.save(configPath);
        } catch (IOException e) {
            if (replacement != null) replacement.close();
            if (released) {
                try { bridge = new Bridge(config.bindHost(), config.port, config.token, enabled, version, jobs).acceptRequests(); }
                catch (IOException restoreError) { startupError = restoreError.getMessage(); e.addSuppressed(restoreError); }
            }
            throw e;
        }
        if (replacement != null) { if (bridge != null) bridge.close(); bridge = replacement.acceptRequests(); }
        else bridge.setToken(next.token);
        config = next.copy(); startupError = null;
    }
    private record Status(boolean enabled, String version, long activeTasks) { }
    private Status status() {
        return new Status(enabled(), version, Arrays.stream(jobs.all()).filter(Bridge.Job::isLive).count());
    }
    private int reportStatus() {
        Status current = status();
        ClientPlatform.chat(Component.empty().withStyle(Style.EMPTY.withColor(0xFFFFFF))
            .append(colored("[Minecraft_MCP]", "#FFAA00"))
            .append(" MCP ")
            .append(current.enabled() ? "enabled" : "disabled")
            .append(" · Active tasks: ")
            .append(colored(Long.toString(current.activeTasks()), "#5555FF")));
        return 1;
    }
    private void handle(Bridge.Request request) {
        try {
            JsonObject req = JsonParser.parseString(request.body).getAsJsonObject();
            String op = req.get("op").getAsString();
            if (!enabled() && !Set.of("stop","screenshot","status").contains(op)) throw new IllegalStateException("Agent control disabled. Use /mcp start in Minecraft.");
            switch (op) {
                case "status" -> request.complete(status());
                case "execute" -> {
                    String code = req.get("code").getAsString();
                    JsonObject args = req.has("args") ? req.getAsJsonObject("args") : new JsonObject();
                    Bridge.Job job = jobs.create(req.has("keep_alive") && req.get("keep_alive").getAsBoolean());
                    var core = JsMacrosClient.clientCore;
                    EventCustom event = new EventCustom(core, "MinecraftMcpExecute"); event.putObject("job", job); event.putString("args", args.toString());
                    event.putString("runtime", prelude); event.putString("code", code);
                    File file = req.has("file") && !req.get("file").isJsonNull() ? new File(req.get("file").getAsString()) : null;
                    try {
                        File sourceFile = (file == null ? new File("inline.js") : file).getCanonicalFile();
                        event.putObject("sourceFile", sourceFile);
                        event.putString("scriptName", file == null ? "inline.js" : file.getName());
                        var container = core.exec("js", bootstrap, file == null ? null : sourceFile, event, () -> finishJob(job, null),
                            e -> finishJob(job, scriptError(e, sourceFile.toPath())));
                        job.attach(container.getCtx());
                    } catch (Throwable e) { finishJob(job, e.toString()); }
                    request.complete(Map.of("task", job.id));
                }
                case "stop" -> {
                    if (req.has("task")) stopJob(jobs.get(req.get("task").getAsString()));
                    else stopAll();
                    request.complete(status());
                }
                case "chat" -> {
                    String message = req.get("message").getAsString();
                    if (message.isEmpty() || message.length() > 2000) throw new IllegalArgumentException("Message must be 1–2000 characters");
                    MutableComponent text = colored("[" + config.tag + "]", config.tagColor);
                    if (!config.name.isEmpty()) text.append(colored(" " + config.name, config.nameColor));
                    ClientPlatform.chat(text.append(colored(" " + message, config.messageColor)));
                    request.complete(Map.of("displayed", true));
                }
                case "screenshot" -> capture(request);
                default -> throw new IllegalArgumentException("Unknown operation");
            }
        } catch (Throwable e) { request.complete(Bridge.error(e.toString())); }
    }
    private static String scriptError(Throwable error, Path entry) {
        // JsMacros supplies structured locations and ends the stack at Context.eval.
        // Only location paths are formatted; exception messages are left untouched.
        var result = new StringBuilder();
        for (var frame = JsMacrosClient.clientCore.wrapException(error); frame != null; frame = frame.next) {
            if (!result.isEmpty()) result.append("\n   ");
            result.append(frame.message);
            if (frame.location instanceof GuestLocation location) {
                Path path = location.file.toPath().toAbsolutePath().normalize();
                Path display = path.equals(entry) ? path.getFileName() : path;
                result.append(" (").append(display.toString().replace(File.separatorChar, '/'))
                    .append(':').append(location.line).append(':').append(location.column).append(')');
            } else if (frame.location != null) result.append(" (").append(frame.location).append(')');
        }
        return result.toString();
    }
    private void capture(Bridge.Request request) {
        ClientPlatform.capture(image -> {
            // GPU capture occurs on the client; JPEG encoding/file I/O is off-thread.
            CompletableFuture.runAsync(() -> {
                Path path = null;
                try (image) {
                    path = Files.createTempFile("minecraft-mcp-capture-", ".jpg");
                    var pixels = MemoryUtil.memByteBuffer(image.getPointer(), image.getWidth() * image.getHeight() * image.format().components());
                    if (!STBImageWrite.stbi_write_jpg(path.toString(), image.getWidth(), image.getHeight(), image.format().components(), pixels, 90))
                        throw new IOException("JPEG encoding failed");
                    String data = Base64.getEncoder().encodeToString(Files.readAllBytes(path));
                    request.complete(Map.of("mimeType", "image/jpeg", "data", data));
                } catch (Exception e) { request.complete(Bridge.error(e.toString())); }
                finally { if (path != null) try { Files.deleteIfExists(path); } catch (IOException e) { LOG.warn("Capture cleanup failed", e); } }
            });
        });
    }
    private static MutableComponent colored(String text, String color) {
        return Component.literal(text).withStyle(Style.EMPTY.withColor(TextColor.parseColor(color).getOrThrow()));
    }
    private void finishJob(Bridge.Job job, String error) {
        Minecraft.getInstance().execute(() -> {
            try {
                if (!job.keepAlive || error != null) closeJob(job, false);
            } finally { job.finish(error); }
        });
    }
    private void stopJob(Bridge.Job job) {
        if (job == null) throw new IllegalArgumentException("Unknown task");
        // Closing a callback context can change active to completed; capture it first.
        boolean cancelled = job.isLive();
        closeJob(job, cancelled);
    }
    private void closeJob(Bridge.Job job, boolean cancelled) {
        BaseScriptContext<?> ctx = job.getContext();
        try {
            if (ctx != null && !ctx.isContextClosed()) {
                try {
                    for (var entry : new ArrayList<>(ctx.eventListeners.entrySet()))
                        JsMacrosClient.clientCore.eventRegistry.removeListener(entry.getValue(), entry.getKey());
                } finally { ctx.closeContext(); }
            }
        } finally { job.stopped(cancelled); }
    }
    void stopAll() {
        for (Bridge.Job job : jobs.all()) {
            try { stopJob(job); } catch (Throwable e) { LOG.warn("Task cleanup failed", e); }
        }
        FKeyBind keys = new FKeyBind(JsMacrosClient.clientCore);
        for (String key : new ArrayList<>(keys.getPressedKeys())) keys.releaseKey(key);
    }
    void close() { try { stopAll(); } finally { if (bridge != null) bridge.close(); bridge = null; } }
}
