package minecraft.mcp;

import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import com.jsmacrosce.jsmacros.core.MethodWrapper;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public final class ScriptThreads {
    private ScriptThreads() { }

    public static IntegratedServer server() {
        return Minecraft.getInstance().getSingleplayerServer();
    }

    public static boolean isServerThread(IntegratedServer server) { return server.isSameThread(); }

    public static void runOnServer(IntegratedServer server, MethodWrapper<?, ?, ?, ?> callback) throws InterruptedException {
        FutureTask<Void> task = new FutureTask<>(callback, null);
        server.execute(task);
        // Waiting in native Java lets JsMacros yield and reacquire the Graal context.
        callback.getCtx().wrapSleep(() -> {
            try { task.get(); }
            catch (ExecutionException e) { throw new RuntimeException(e.getCause()); }
        });
    }
}
