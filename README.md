<p align="center">
  <img src="assets/banner.webp" width="100%" alt="Minecraft MCP logo over a gameplay capture of a stone bridge and riverside workshop beneath snowy hills" />
</p>
<h1 align="center">Minecraft MCP</h1>
<p align="center">Let an AI agent play in your Minecraft client. Take over with <code>/mcp stop</code>.</p>
<p align="center">
  <a href="https://www.npmjs.com/package/@makkch/minecraft-mcp"><img src="https://img.shields.io/npm/v/%40makkch%2Fminecraft-mcp?style=flat-square&amp;color=3f7d49" alt="npm version" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-586069?style=flat-square" alt="License: MIT" /></a>
  <a href="https://github.com/MakkCH/minecraft_mcp/releases"><img src="https://img.shields.io/badge/loader-Fabric%20%7C%20NeoForge-8b7355?style=flat-square" alt="Fabric and NeoForge" /></a>
  <a href="#remote-connection"><img src="https://img.shields.io/badge/MCP-stdio-315b7d?style=flat-square" alt="MCP: stdio" /></a>
</p>
<p align="center">
  <a href="README.md">English</a> · <a href="README.zh-Hant.md">繁體中文</a><br />
  <a href="#gallery">Gallery</a> · <a href="#requirements">Requirements</a> · <a href="#installation">Installation</a> · <a href="#staying-in-control">Staying in control</a> · <a href="#remote-connection">Remote connection</a>
</p>

The agent controls your character with JsMacrosCE scripts: it writes one, runs it, reads the output, takes a screenshot, and reports in chat. You watch from your own point of view and type `/mcp stop` whenever you want the controls back.

## Gallery

Everything here was done by an agent through Minecraft MCP. [Browse all projects](assets/projects/README.md).

<table>
  <tr>
    <td colspan="2" valign="top">
      <a href="assets/projects/atm10-sky/README.md"><img src="assets/projects/atm10-sky/images/atm-star.webp" width="854" alt="The first ATM Star in MarblePath01's survival inventory" /></a>
      <h3>An AI agent earned the ATM Star in 127 hours</h3>
      <p>The world's first known AI-agent run from a fresh ATM10 sky island to an ATM Star. GPT-6.2-Sol built factories, recovered from disasters and defeated the Chaos Guardian using Minecraft MCP.</p>
      <p>ATM10: To the Sky 2.4.0 · December 1–6, 2026. <a href="assets/projects/atm10-sky/README.md">The run, screenshots and world save</a></p>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <a href="assets/projects/end-poem/README.md"><img src="assets/projects/end-poem/images/exit-portal.webp" alt="The dragon egg and active exit portal after the final fight" /></a>
      <h3>From an empty inventory to the End Poem</h3>
      <p>A Codex agent (<code>gpt-6-astra</code>, <code>high</code> reasoning effort) started with nothing, gathered resources, reached the End, and defeated the Ender Dragon. It wrote and revised its own JavaScript along the way: mining, trading, recovering gear after deaths, building safer routes, and finally setting off beds from behind a wall.</p>
      <p>Java 26.3, Normal difficulty, about 8 hours 25 minutes. <a href="assets/projects/end-poem/README.md">Full run and retrospective</a></p>
    </td>
    <td width="50%" valign="top">
      <a href="assets/projects/f36/README.md"><img src="assets/projects/f36/images/cartless-core.webp" alt="The F36 cartless loader core" /></a>
      <h3>F36: a compact 6× shulker box loader</h3>
      <p>A 3×3×4 single-item shulker box loader designed by GPT-6 Astra. Modules with minecarts tile every three blocks at the same height. A single module runs without a minecart.</p>
      <p>Schematics exported from Java 26.3. <a href="https://www.bilibili.com/video/BV1JBW76CEM5/">Watch the video</a> · <a href="assets/projects/f36/README.md">Download the schematics</a></p>
    </td>
  </tr>
</table>

The banner scene was built and captured in Minecraft by GPT-6 Astra using Minecraft MCP.

## Requirements

Choose the `-fabric` or `-neoforge` JAR for your Minecraft version group (`minecraft-mcp-<version>+<group>-<loader>.jar`).

| Minecraft Java Edition | JAR group |
| --- | --- |
| 1.21.5 | 1.21.5 |
| 1.21.8 | 1.21.8 |
| 1.21.10 | 1.21.10 |
| 1.21.11 | 1.21.11 |
| 26.1, 26.1.1, 26.1.2 | 26.1 |
| 26.2 | 26.2 |
| 26.3 | 26.3 |

| Component | Requirement |
| --- | --- |
| Loader | Fabric Loader 0.19.5+ with Fabric API, or NeoForge for your Minecraft version |
| Java | Java 21 for 1.21.x, Java 25 for 26.x |
| JsMacrosCE | [2.3.0](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.3.0) recommended. [2.2.0](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.2.0) is also supported. Choose the JAR for your Minecraft version and loader. Use the 26.1.2 JAR for the 26.1 group |
| Node.js | 22+ for the MCP server; 22.20+ for [Skills CLI](https://github.com/vercel-labs/skills) |
| Agent | Codex, Claude Code, Claude Desktop, Cursor, or any client with stdio MCP support |
| Baritone | Optional, strongly recommended for navigation and resource gathering |

## Installation

There are three things to install:

| Component | Where | What it does |
| --- | --- | --- |
| **Mod** | Minecraft | Receives commands and runs them in the game |
| **Skill** | Agent | Teaches the agent how to write scripts and which APIs exist |
| **MCP server** | Agent | Exposes the game as tools the agent can call |

We recommend running the agent, MCP server, and Minecraft on the same computer.

### 1. Install the mod

1. Download the mod JAR for your Minecraft version from [GitHub Releases](https://github.com/MakkCH/minecraft_mcp/releases) (not the `-sources.jar`).
2. Put it in your game's `mods/` folder together with JsMacrosCE.
3. Launch the game and press **F8** to open the settings screen.
4. Copy the **token** and note the **port** (normally `28473`). You need both in step 3.

`/mcp config` opens the same screen. So does Mods → Minecraft MCP → Configure if you have [Mod Menu](https://modrinth.com/mod/modmenu). F8 can be rebound in Minecraft's Controls settings.

The screen also lets you enable **Allow remote** (off by default), configure automatic startup, and customize the `[AGENT]` chat tag, name, and colors.

<details>
<summary>Where is my <code>mods/</code> folder?</summary>

| Launcher | Location |
| --- | --- |
| Official Minecraft Launcher | `mods/` inside the installation's Game Directory. By default `.minecraft/mods/` on Windows/Linux, `~/Library/Application Support/minecraft/mods/` on macOS |
| Prism Launcher, MultiMC | Open the instance's Minecraft folder; usually `.minecraft/mods/` inside the instance folder |
| Other launchers | Open the instance's game folder and use its `mods/` |

</details>

### 2. Install the Skill

```sh
npx skills add MakkCH/minecraft_mcp --skill minecraft-mcp -g
```

Pick your agent when prompted, or name it directly with `-a codex`, `-a claude-code`, or `-a cursor`. The `-g` flag installs the Skill for all your projects. Leave it out to install for the current project only.

If your client has no Skill support, give the agent [SKILL.md](skills/minecraft-mcp/SKILL.md) as instructions and make sure it can read the files that document refers to.

### 3. Add the MCP server

Add a **stdio** MCP server in your agent client, using the token from step 1 and the game's URL. The URL defaults to `http://127.0.0.1:28473/`; if F8 shows a different port, change the port in the URL.

<details open>
<summary>Codex</summary>

Add this to `~/.codex/config.toml`. If a `minecraft_mcp` entry already exists, edit it instead of adding a second one. ([Codex MCP documentation](https://developers.openai.com/codex/mcp))

```toml
[mcp_servers.minecraft_mcp]
command = "npx"
args = ["-y", "@makkch/minecraft-mcp@latest"]

[mcp_servers.minecraft_mcp.env]
MINECRAFT_MCP_TOKEN = "YOUR_TOKEN"
MINECRAFT_MCP_URL = "http://127.0.0.1:28473/"
```

</details>

<details>
<summary>Claude Code</summary>

([MCP documentation](https://code.claude.com/docs/en/mcp))

```sh
claude mcp add --env MINECRAFT_MCP_TOKEN=YOUR_TOKEN \
  --env MINECRAFT_MCP_URL=http://127.0.0.1:28473/ --transport stdio --scope user minecraft_mcp \
  -- npx -y @makkch/minecraft-mcp@latest
```

</details>

<details>
<summary>Cursor / Claude Desktop</summary>

For Cursor, add this to `~/.cursor/mcp.json` or your project's `.cursor/mcp.json`. For Claude Desktop, add it to `claude_desktop_config.json`. ([Cursor documentation](https://cursor.com/docs/mcp) · [Claude Desktop guide](https://modelcontextprotocol.io/docs/develop/connect-local-servers))

```json
{
  "mcpServers": {
    "minecraft_mcp": {
      "command": "npx",
      "args": ["-y", "@makkch/minecraft-mcp@latest"],
      "env": {
        "MINECRAFT_MCP_TOKEN": "YOUR_TOKEN",
        "MINECRAFT_MCP_URL": "http://127.0.0.1:28473/"
      }
    }
  }
}
```

</details>

<details>
<summary>Other clients (setup form)</summary>

| Field | Value |
| --- | --- |
| Name | `minecraft_mcp` |
| Transport | `stdio` |
| Command | `npx` |
| Arguments | `-y` and `@makkch/minecraft-mcp@latest` (two separate arguments) |
| Environment | `MINECRAFT_MCP_TOKEN`, `MINECRAFT_MCP_URL` |

</details>

Good to know:

- `npx -y @makkch/minecraft-mcp@latest` is meant to be run by your MCP client. Run it yourself in a terminal and you only get a process waiting for input.
- To pin the MCP server, replace `latest` in the package specifier with a version number that is [compatible](#versions-and-compatibility) with your mod.
- The token gives control of your game. Keep it out of shared repositories.

### 4. Try it

Restart your client's MCP connection, start a new chat, and say:

> Inspect my Minecraft client and tell me what you can see.

> Gather some wood nearby and keep me updated in chat.

If nothing happens, see [Connection help](#connection-help).

<details>
<summary>Other ways to install: release archive, Codex plugin</summary>

**Archive (`.tgz`)**: download it from the release and extract it. In your MCP configuration, set the command to `node` and the argument to the absolute path of `src/server.mjs`; the environment variables stay the same. Install the Skill as in step 2.

**Codex plugin**: still available and includes the Skill, but not recommended for new installations. Use the standalone setup above to configure the token and URL for each game instance ([Codex MCP settings](https://developers.openai.com/codex/mcp#plugin-provided-mcp-servers)). See [Codex plugin installation](https://developers.openai.com/plugins/build/plugins).

If you already use the plugin and want to switch to the standalone setup above, disable the plugin before enabling the standalone MCP server and Skill.

</details>

## Staying in control

| In Minecraft | Effect |
| --- | --- |
| `/mcp stop` | Disables the agent, stops MCP tasks, runs their registered cleanup, and releases pressed keys |
| `/mcp start` | Allows the agent to act again |
| `/mcp status` | Shows whether control is enabled and how many tasks are running |
| `/mcp config` or F8 | Opens the settings screen |

- While disabled, the agent can still take screenshots. If another mod continues an action, use that mod's stop control.
- Disconnecting from a server or leaving a singleplayer world cancels running tasks. Changing dimensions does not.
- `[AGENT]` messages appear only in your own chat. They are not sent to multiplayer servers.
- The mod interface is in English.

The agent’s actions change your world and inventory.

## Remote connection

<details>
<summary>Optional: connect to a game on another computer</summary>

Script contents can be sent to another computer, but `require()` and other file access use the game computer's filesystem. Use self-contained scripts or prepare dependencies on the game computer yourself.

1. Enable **Allow remote** in the game's F8 settings and press Apply. Allow the game port through its firewall.
2. In your agent's MCP configuration, set `MINECRAFT_MCP_URL` to the game's address, such as `http://192.168.1.20:28473/`.
3. Use the token from the game's F8 screen, then restart the MCP connection.

Alternatively, leave **Allow remote** off and use an SSH tunnel:

```sh
ssh -N -L 38473:127.0.0.1:28473 user@game-host
```

Set the URL to `http://127.0.0.1:38473/`. `MINECRAFT_MCP_URL` also accepts HTTPS, IPv6, custom ports, and proxy path prefixes.

Scripts run with the full permissions of the Minecraft process. Connect only trusted agents; use SSH or HTTPS across untrusted networks to protect the token and script contents. Custom addresses and **Allow remote** require 0.4.0 or later.

</details>

## Connection help

| Symptom | What to do |
| --- | --- |
| Connection refused | Check that you launched the instance with the mod, and compare the port with F8 |
| Authentication failed / HTTP 401 | The token does not match F8. Fix it and restart the MCP connection |
| Agent control disabled | Type `/mcp start` in the game |
| Agent cannot find the tools | Check that the MCP server is enabled and Node.js is installed, then start a new chat |
| Port already in use | When running several game instances, give each a different port in F8 |
| Incompatible Minecraft MCP versions | Update the mod and MCP server to [compatible versions](#versions-and-compatibility) |
| Remote connection refused / 404 | Check in order: **Allow remote**, IP and port, firewall, tunnel or proxy, URL prefix |

## Updating

| Component | How |
| --- | --- |
| Mod | Download the new JAR from [Releases](https://github.com/MakkCH/minecraft_mcp/releases), close the game, replace the old file in `mods/` |
| MCP server (npm) | With `@latest`, restart the MCP connection. If pinned, change the version number in your configuration first |
| Skill | `npx skills update minecraft-mcp -g` (use `-p` for a project-level install) |
| Archive | Replace the extracted folder and restart the MCP connection |
| Codex plugin | Update from the source you installed it from, then start a new chat |

Updating does not touch your settings in the game or in the agent client. Update the MCP server and installed Skill together. Check that the MCP server is compatible with your mod.

## Versions and compatibility

The mod and the agent package (MCP server, Skill, Codex plugin) share the first two parts of the version number. The third part moves independently.

- **Same first two parts means compatible.** Mod 0.4.2 works with MCP server 0.4.0.
- When the interface between the two changes, both move to the next minor version together.

The MCP server checks the mod version when connecting. Different major or minor versions are rejected before game actions run.

## Development

```text
src/                  MCP server (Node.js, stdio)
skills/minecraft-mcp/  Skill: instructions, API lookup, script utilities, examples
mod/                  Fabric and NeoForge client mod
tests/                Protocol tests and real-client integration tests
scripts/              Developer utilities
assets/               Icons, README media, gallery projects
.claude-plugin/       Claude Code plugin metadata
.codex-plugin/        Codex plugin metadata
.mcp.json             MCP server launch configuration
```

### Build the mod

Stonecutter shares the mod source across both loaders and seven Minecraft targets. Run Gradle with JDK 25. Install JDK 21 as well for 1.21.x builds.

```sh
./gradlew build -PmcProfile=1.21.8 -Ploader=fabric
./gradlew build -PmcProfile=26.3 -Ploader=neoforge
```

Use `gradlew.bat` on Windows. JARs appear in `mod/versions/<Minecraft>-<loader>/build/libs/`. The 26.1 group uses the 26.1.2 build directory.

### Package the agent bundle

Requires Node.js 22 or later:

```sh
npm ci
mkdir -p build/distributions
npm pack --pack-destination build/distributions
```

The package contains the MCP server, its dependencies, the Skill, plugin metadata, README, and icons. Gallery project files are left out.

### Tests

| Command | Checks | Needs |
| --- | --- | --- |
| [`npm test`](tests/protocol.test.mjs) | MCP negotiation, tool list, argument validation | Nothing |
| [`npm run test:execute`](tests/execute.test.mjs) | Arguments, local files, diagnostics, 30-second waits | A local running game |
| [`npm run test:runtime`](tests/runtime.test.mjs) | Script execution, game-thread callbacks, mod discovery, screenshots | A running game |
| [`npm run test:mod`](tests/mod.test.mjs) | Settings screen, token change and authentication, Mod Menu entry (if installed) | A running game |
| [`npm run test:live`](tests/live.test.mjs) | Movement, Baritone navigation, output, cancellation, markers, scoped stop, and stop-all | A loaded test world; Baritone for navigation |

The game tests connect to a Minecraft client set aside for testing and take its port and token from environment variables. To start one:

```sh
./gradlew runClient -PmcProfile=26.1 -Ploader=fabric -PmcpRunDir=/absolute/test-instance
```

The default run directory is `run/<Minecraft>-<loader>/`. When running several test clients, give each its own port and token.

[Skill](skills/minecraft-mcp/SKILL.md) · [JsMacrosCE API](https://jsmacrosce.com/) · [Mod discovery](skills/minecraft-mcp/references/mods.md) · [Script utilities](skills/minecraft-mcp/scripts) · [Examples](skills/minecraft-mcp/examples)

## License

[MIT](LICENSE) © 2026 [Mak](https://github.com/MakkCH). Bundled third-party dependencies retain their own licenses.
