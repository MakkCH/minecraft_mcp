<p align="center">
  <img src="assets/banner.webp" width="100%" alt="Minecraft MCP 原始 logo 與遊戲實景：雪山下的石橋與河畔小屋" />
</p>
<h1 align="center">Minecraft MCP</h1>
<p align="center">讓 AI Agent 操作你的 Minecraft 客戶端，隨時用 <code>/mcp stop</code> 接手。</p>
<p align="center">
  <a href="https://www.npmjs.com/package/@makkch/minecraft-mcp"><img src="https://img.shields.io/npm/v/%40makkch%2Fminecraft-mcp?style=flat-square&amp;color=3f7d49" alt="npm version" /></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/license-MIT-586069?style=flat-square" alt="License: MIT" /></a>
  <a href="https://github.com/MakkCH/minecraft_mcp/releases"><img src="https://img.shields.io/badge/loader-Fabric%20%7C%20NeoForge-8b7355?style=flat-square" alt="Fabric and NeoForge" /></a>
  <a href="#remote-連線"><img src="https://img.shields.io/badge/MCP-stdio-315b7d?style=flat-square" alt="MCP: stdio" /></a>
</p>
<p align="center">
  <a href="README.md">English</a> · <a href="README.zh-Hant.md">繁體中文</a><br />
  <a href="#作品展示">作品展示</a> · <a href="#系統需求">系統需求</a> · <a href="#安裝">安裝</a> · <a href="#掌握控制權">掌握控制權</a> · <a href="#remote-連線">Remote 連線</a>
</p>

Agent 用 JsMacrosCE 腳本操作你的角色。它會寫腳本、執行、看輸出、截圖，並在聊天欄回報。你在自己的視角看著它玩，想接手時輸入 `/mcp stop`。

<a id="gallery"></a>

## 作品展示

以下作品由 Agent 使用 Minecraft MCP 完成。[瀏覽全部](assets/projects/README.md)（詳細記錄為英文）。

<table>
  <tr>
    <td colspan="2" valign="top">
      <a href="assets/projects/atm10-sky/README.md"><img src="assets/projects/atm10-sky/images/atm-star.webp" width="854" alt="MarblePath01 生存背包裡的第一顆 ATM Star" /></a>
      <h3>AI 用 127 小時，從空島做到 ATM Star</h3>
      <p>全球首個已知由 AI Agent 從全新 ATM10 空島取得 ATM Star 的紀錄。GPT-6.2-Sol 使用 Minecraft MCP 建造產線、從災難中復原，並擊敗混沌守衛。</p>
      <p>ATM10: To the Sky 2.4.0 · 2026 年 12 月 1–6 日。<a href="assets/projects/atm10-sky/README.md">通關紀錄、截圖與世界存檔</a></p>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <a href="assets/projects/end-poem/README.md"><img src="assets/projects/end-poem/images/exit-portal.webp" alt="擊敗終界龍後的龍蛋與返回傳送門" /></a>
      <h3>從空背包到終末之詩</h3>
      <p>一個 Codex Agent（<code>gpt-6-astra</code>，<code>high</code> reasoning effort）從零開始收集資源、抵達終界、擊敗終界龍。過程中它自己編寫和修改 JavaScript：採礦、交易、死亡後撿回裝備、修安全路線，最後躲在防護牆後引爆床。</p>
      <p>Java 26.3，普通難度，約 8 小時 25 分鐘。<a href="assets/projects/end-poem/README.md">完整過程與復盤</a></p>
    </td>
    <td width="50%" valign="top">
      <a href="assets/projects/f36/README.md"><img src="assets/projects/f36/images/cartless-core.webp" alt="F36 無礦車單核心" /></a>
      <h3>F36：緊湊的 6 倍速界伏盒打包機</h3>
      <p>GPT-6 Astra 設計的 3×3×4 單物品界伏盒打包機。帶礦車的版本可以同高度、每三格平鋪。單核心獨立運作時不需要礦車。</p>
      <p>投影匯出自 Java 26.3。<a href="https://www.bilibili.com/video/BV1JBW76CEM5/">觀看影片</a> · <a href="assets/projects/f36/README.md">下載投影</a></p>
    </td>
  </tr>
</table>

Banner 場景由 GPT-6 Astra 使用 Minecraft MCP 在 Minecraft 中搭建並拍攝。

## 系統需求

依 Minecraft 版本組別和載入器選擇對應的 JAR（`minecraft-mcp-<版本>+<組別>-<載入器>.jar`）。

| Minecraft Java 版 | JAR 組別 |
| --- | --- |
| 1.21.5 | 1.21.5 |
| 1.21.8 | 1.21.8 |
| 1.21.10 | 1.21.10 |
| 1.21.11 | 1.21.11 |
| 26.1、26.1.1、26.1.2 | 26.1 |
| 26.2 | 26.2 |
| 26.3 | 26.3 |

| 元件 | 需求 |
| --- | --- |
| 載入器 | Fabric Loader 0.19.5+ 和 Fabric API，或對應遊戲版本的 NeoForge |
| Java | 1.21.x 用 Java 21，26.x 用 Java 25 |
| JsMacrosCE | 建議安裝 [2.3.0](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.3.0)，也支援 [2.2.0](https://github.com/JsMacrosCE/JsMacros/releases/tag/v2.2.0)。選擇符合 Minecraft 版本和載入器的 JAR。26.1 系列使用 26.1.2 的 JAR |
| Node.js | MCP server 需要 22+；[Skills CLI](https://github.com/vercel-labs/skills) 需要 22.20+ |
| Agent | Codex、Claude Code、Claude Desktop、Cursor，或任何支援 stdio MCP 的客戶端 |
| Baritone | 選用，強烈建議安裝，供 Agent 尋路及採集資源 |

## 安裝

要裝三樣東西：

| 元件 | 裝在哪裡 | 作用 |
| --- | --- | --- |
| **模組** | Minecraft | 在遊戲裡接收並執行指令 |
| **Skill** | Agent | 教 Agent 怎麼寫腳本、有哪些 API |
| **MCP server** | Agent | 把遊戲操作變成 Agent 可以呼叫的工具 |

建議將 Agent、MCP server 和 Minecraft 裝在同一台電腦。

### 1. 安裝模組

1. 到 [GitHub Releases](https://github.com/MakkCH/minecraft_mcp/releases) 下載對應 Minecraft 版本的模組 JAR（不要選 `-sources.jar`）。
2. 把它和 JsMacrosCE 放進遊戲的 `mods/` 資料夾。
3. 啟動遊戲，按 **F8** 開啟設定畫面。
4. 複製畫面上的 **token**，記下 **port**（通常是 `28473`），下面第 3 步會用到。

設定畫面也可以用 `/mcp config` 開啟；裝了 [Mod Menu](https://modrinth.com/mod/modmenu) 的話，還可以從 Mods → Minecraft MCP → Configure 進入。F8 可以在遊戲的控制設定裡改綁。

畫面上還能調整：**Allow remote**（預設關閉）、是否自動啟動、聊天欄的 `[AGENT]` 標籤、名稱和顏色。

<details>
<summary>找不到 <code>mods/</code> 資料夾？</summary>

| 啟動器 | 位置 |
| --- | --- |
| 官方 Minecraft Launcher | 該安裝的 Game Directory 下的 `mods/`。預設是 Windows/Linux 的 `.minecraft/mods/`，macOS 的 `~/Library/Application Support/minecraft/mods/` |
| Prism Launcher、MultiMC | 開啟該實例的 Minecraft 資料夾，通常是實例資料夾內的 `.minecraft/mods/` |
| 其他啟動器 | 開啟該實例的遊戲資料夾，裡面的 `mods/` |

</details>

### 2. 安裝 Skill

```sh
npx skills add MakkCH/minecraft_mcp --skill minecraft-mcp -g
```

依提示選擇你的 Agent。也可以直接指定：`-a codex`、`-a claude-code` 或 `-a cursor`。`-g` 表示裝到使用者層級，所有專案都能用；不加則只裝到目前專案。

如果你的客戶端不支援 Skill，把 [SKILL.md](skills/minecraft-mcp/SKILL.md) 當作指令提供給 Agent，並確保它讀得到裡面引用的檔案。

### 3. 加入 MCP server

在你的 Agent 客戶端新增一個 **stdio** MCP server，填入第 1 步拿到的 token 和遊戲 URL。URL 預設為 `http://127.0.0.1:28473/`；如果 F8 顯示其他 port，請修改 URL 中的 port。

<details open>
<summary>Codex</summary>

把以下內容加到 `~/.codex/config.toml`。已經有 `minecraft_mcp` 項目的話，改原來的，不要重複新增。（[Codex MCP 文件](https://developers.openai.com/codex/mcp)）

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

（[MCP 文件](https://code.claude.com/docs/en/mcp)）

```sh
claude mcp add --env MINECRAFT_MCP_TOKEN=YOUR_TOKEN \
  --env MINECRAFT_MCP_URL=http://127.0.0.1:28473/ --transport stdio --scope user minecraft_mcp \
  -- npx -y @makkch/minecraft-mcp@latest
```

</details>

<details>
<summary>Cursor／Claude Desktop</summary>

Cursor 加到 `~/.cursor/mcp.json` 或專案的 `.cursor/mcp.json`；Claude Desktop 加到 `claude_desktop_config.json`。（[Cursor 文件](https://cursor.com/docs/mcp) · [Claude Desktop 指南](https://modelcontextprotocol.io/docs/develop/connect-local-servers)）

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
<summary>其他客戶端（設定表單）</summary>

| 欄位 | 值 |
| --- | --- |
| 名稱 | `minecraft_mcp` |
| 傳輸方式 | `stdio` |
| 執行程式 | `npx` |
| 參數 | `-y` 和 `@makkch/minecraft-mcp@latest`（兩個獨立參數） |
| 環境變數 | `MINECRAFT_MCP_TOKEN`、`MINECRAFT_MCP_URL` |

</details>

幾點提醒：

- `npx -y @makkch/minecraft-mcp@latest` 是給 MCP 客戶端執行的。自己在終端跑它，只會得到一個等待輸入的程序。
- 要固定 MCP server 版本，請將套件名稱後的 `latest` 換成與模組[相容](#版本與相容性)的版本號。
- token 等同於遊戲的控制權，不要提交到共用的儲存庫。

### 4. 試試看

重啟客戶端的 MCP 連線，開一個新對話，然後說：

> 檢查我的 Minecraft 客戶端，告訴我你看到了什麼。

> 在附近收集一些木頭，並在聊天欄回報進度。

沒反應的話，見[疑難排解](#疑難排解)。

<details>
<summary>其他安裝方式：Release 壓縮檔、Codex 外掛</summary>

**壓縮檔（`.tgz`）**：從 Release 下載並解壓，在 MCP 設定中把執行程式改為 `node`，參數改為 `src/server.mjs` 的絕對路徑，環境變數不變。Skill 仍依第 2 步安裝。

**Codex 外掛**：仍然提供，內含 Skill，但不建議新使用者採用。要為每個遊戲實例分別設定 token 和 URL，請用上面的獨立安裝（[Codex MCP 設定](https://developers.openai.com/codex/mcp#plugin-provided-mcp-servers)）。安裝方式見 [Codex 文件](https://developers.openai.com/plugins/build/plugins)。

如果你已經在用外掛，又想改用上面的獨立安裝：先停用外掛，再啟用獨立安裝的 MCP server 和 Skill。

</details>

## 掌握控制權

| 在 Minecraft 裡 | 效果 |
| --- | --- |
| `/mcp stop` | 停用 Agent、停止 MCP 任務、執行任務登記的清理動作並鬆開按鍵 |
| `/mcp start` | 重新允許 Agent 操作 |
| `/mcp status` | 顯示是否啟用，以及執行中的任務數 |
| `/mcp config` 或 F8 | 開啟設定畫面 |

- 停用後 Agent 仍可截圖。如果其他模組還在執行動作，請用該模組的停止功能。
- 離開伺服器或單人世界時，任務會自動取消；切換維度不會。
- `[AGENT]` 訊息只顯示在你自己的聊天欄，不會傳到多人伺服器。
- 模組介面目前只有英文。

Agent 的操作會改變你的世界和背包。

## Remote 連線

<details>
<summary>選用：連接另一台電腦上的遊戲</summary>

可以把腳本內容送到另一台電腦執行，但 `require()` 和其他檔案存取使用的是遊戲電腦的檔案系統。跨機器時，使用自足的腳本或自行準備遊戲端的依賴。

1. 在遊戲的 F8 設定開啟 **Allow remote** 並按 Apply，讓防火牆放行遊戲的 port。
2. 在 Agent 的 MCP 設定中，將 `MINECRAFT_MCP_URL` 設為遊戲地址，例如 `http://192.168.1.20:28473/`。
3. 使用遊戲 F8 畫面的 token，然後重啟 MCP 連線。

也可以保持 **Allow remote** 關閉，使用 SSH 隧道：

```sh
ssh -N -L 38473:127.0.0.1:28473 user@game-host
```

此時 URL 設為 `http://127.0.0.1:38473/`。`MINECRAFT_MCP_URL` 也接受 HTTPS、IPv6、自訂 port 和代理路徑前綴。

腳本擁有 Minecraft 程序的全部權限。只連接可信任的 Agent；經過不可信任的網路時使用 SSH 或 HTTPS，避免暴露 token 和腳本內容。自訂地址與 **Allow remote** 需要 0.4.0 或更新。

</details>

<a id="連線疑難排解"></a>

## 疑難排解

| 狀況 | 怎麼處理 |
| --- | --- |
| Connection refused | 確認啟動的是裝了模組的那個實例，並核對 F8 上的 port |
| Authentication failed／HTTP 401 | token 和 F8 上的不一致。改好後重啟 MCP 連線 |
| Agent control disabled | 在遊戲裡輸入 `/mcp start` |
| Agent 找不到工具 | 確認 MCP server 已啟用、Node.js 已安裝，然後開一個新對話 |
| Port already in use | 同時開多個遊戲實例時，在 F8 給每個實例設不同的 port |
| Incompatible Minecraft MCP versions | 把模組和 MCP server 更新到[相容的版本](#版本與相容性) |
| Remote 連不上／404 | 依序檢查：**Allow remote** 是否開啟、IP 和 port、防火牆、隧道或代理、URL 前綴 |

## 更新

| 元件 | 做法 |
| --- | --- |
| 模組 | 從 [Releases](https://github.com/MakkCH/minecraft_mcp/releases) 下載新 JAR，關閉遊戲後替換 `mods/` 裡的舊檔 |
| MCP server（npm） | 用 `@latest` 的話，重啟 MCP 連線即可；固定版本的話，先改設定裡的版本號 |
| Skill | `npx skills update minecraft-mcp -g`（專案層級安裝改用 `-p`） |
| 壓縮檔 | 替換解壓後的資料夾，重啟 MCP 連線 |
| Codex 外掛 | 從原本的安裝來源更新，再開新對話 |

更新不會覆蓋你在遊戲裡和 Agent 客戶端裡的設定。MCP server 和已安裝的 Skill 請一起更新，並確認 MCP server 和模組相容。

## 版本與相容性

模組和 Agent 套件（MCP server、Skill、Codex 外掛）的版本號前兩段保持一致，第三段各自遞增：

- **前兩段相同就相容。** 例如模組 0.4.2 可以搭配 MCP server 0.4.0。
- 兩邊之間的介面有變動時，前兩段一起提升。

MCP server 會在連線時檢查模組版本。前兩段不同時，會在執行遊戲操作前拒絕連線。

## 開發

```text
src/                  MCP server（Node.js，stdio）
skills/minecraft-mcp/  Skill：指令、API 查閱方式、工具腳本、範例
mod/                  Fabric 與 NeoForge 客戶端模組
tests/                協定測試與真實客戶端整合測試
scripts/              開發工具
assets/               圖示、README 素材、展示項目
.claude-plugin/       Claude Code 外掛資訊
.codex-plugin/        Codex 外掛資訊
.mcp.json             MCP server 啟動設定
```

### 建置模組

Stonecutter 共用兩個載入器和七組 Minecraft 版本的原始碼。以 JDK 25 執行 Gradle，建置 1.21.x 時也需要 JDK 21。

```sh
./gradlew build -PmcProfile=1.21.8 -Ploader=fabric
./gradlew build -PmcProfile=26.3 -Ploader=neoforge
```

Windows 用 `gradlew.bat`。JAR 位於 `mod/versions/<Minecraft>-<loader>/build/libs/`。26.1 組的建置目錄名為 26.1.2。

### 打包 Agent 套件

需要 Node.js 22 或更新：

```sh
npm ci
mkdir -p build/distributions
npm pack --pack-destination build/distributions
```

套件包含 MCP server、依賴、Skill、外掛資訊、README 和圖示；不包含展示項目的檔案。

### 測試

| 指令 | 檢查內容 | 需要 |
| --- | --- | --- |
| [`npm test`](tests/protocol.test.mjs) | MCP 協商、工具列表、參數驗證 | 無 |
| [`npm run test:execute`](tests/execute.test.mjs) | 參數、本機檔案、錯誤診斷、30 秒等待 | 本機執行中的遊戲 |
| [`npm run test:runtime`](tests/runtime.test.mjs) | 腳本執行、遊戲執行緒回呼、模組探索、截圖 | 執行中的遊戲 |
| [`npm run test:mod`](tests/mod.test.mjs) | 設定畫面、token 更新與驗證、Mod Menu 入口（如有安裝） | 執行中的遊戲 |
| [`npm run test:live`](tests/live.test.mjs) | 移動、Baritone 導航、輸出、取消、標記、停止單一或全部任務 | 已載入的測試世界；導航項目另需 Baritone |

遊戲測試要連到一個專門用來測試的 Minecraft 客戶端，並透過環境變數傳入它的 port 和 token。啟動測試客戶端：

```sh
./gradlew runClient -PmcProfile=26.1 -Ploader=fabric -PmcpRunDir=/absolute/test-instance
```

預設執行目錄是 `run/<Minecraft>-<loader>/`。同時開多個測試客戶端時，給每個設不同的 port 和 token。

[Skill](skills/minecraft-mcp/SKILL.md) · [JsMacrosCE API](https://jsmacrosce.com/) · [模組探索](skills/minecraft-mcp/references/mods.md) · [工具腳本](skills/minecraft-mcp/scripts) · [範例](skills/minecraft-mcp/examples)

## 授權

[MIT](LICENSE) © 2026 [Mak](https://github.com/MakkCH)。隨附的第三方依賴保留各自的授權。
