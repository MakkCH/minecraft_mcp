// Real settings widgets + real HTTP authentication. Use a disposable client.
import test from 'node:test';
import assert from 'node:assert/strict';
import { randomBytes } from 'node:crypto';
import { Client } from '@modelcontextprotocol/sdk/client/index.js';
import { StdioClientTransport } from '@modelcontextprotocol/sdk/client/stdio.js';
import { fileURLToPath } from 'node:url';
import { readConfig } from '../src/config.mjs';

const server=fileURLToPath(new URL('../src/server.mjs',import.meta.url));
const {url,token}=readConfig();
// Exercise Minecraft's real screen API, independently of the bridge adapter.
const screenApi=`
const openScreen = screen => {
  const mc=Client.getMinecraft();
  if (typeof mc.setScreen === 'function') mc.setScreen(screen);
  else if (typeof mc.method_1507 === 'function') mc.method_1507(screen);
  else mc.gui.setScreen(screen);
};
`;
const status=secret=>fetch(new URL('status',url),{headers:{Authorization:`Bearer ${secret}`},signal:AbortSignal.timeout(2000)});
async function execute(secret,code) {
  const client=new Client({name:'minecraft-mcp-settings-check',version:'1'});
  await client.connect(new StdioClientTransport({command:process.execPath,args:[server],env:{MINECRAFT_MCP_URL:url.href,MINECRAFT_MCP_TOKEN:secret}}));
  try {
    const result = await client.callTool({name:'execute', arguments:{code:screenApi+code, wait_ms:15000}});
    assert.notEqual(result.isError,true,JSON.stringify(result));
    const task = JSON.parse(result.content[0].text);
    assert.equal(task.status,'completed',task.error);
    return task.output;
  } finally {
    await client.close();
  }
}
async function applyToken(from, to) {
  // The token changes between submitting the script and reading its result.
  const code=screenApi+`console.log(mcp.mainThread(() => {
    const owner=Java.type('minecraft.mcp.MinecraftMcpClient').INSTANCE;
    const previous=Hud.getOpenScreen();
    openScreen(new (Java.type('minecraft.mcp.SettingsScreen'))(previous, owner));
    try {
      const screen=Hud.getOpenScreen();
      const field=Java.from(screen.getTextFields()).find(w=>w.getLabel().getString()==='Token');
      const input=field.getRaw();
      const named=typeof input.insertText === 'function';
      const fieldState={visible:named ? input.isVisible() : input.method_1885(), editable:field.isEditable()};
      field.setText('',true);
      // Exercise native text insertion and the responder on intermediary Fabric too.
      if (named) input.insertText(${JSON.stringify(to)});
      else input.method_1867(${JSON.stringify(to)});
      Java.from(screen.getButtonWidgets()).find(w=>w.getLabel().getString()==='Apply').click(true);
      return fieldState;
    } finally { openScreen(previous); }
  }));`;
  const submission=await fetch(new URL('command', url), {
    method:'POST', headers:{Authorization:`Bearer ${from}`, 'Content-Type':'application/json'},
    body:JSON.stringify({op:'execute', code}), signal:AbortSignal.timeout(5000)
  });
  assert.equal(submission.status,200);
  const {task}=await submission.json();
  assert.ok(task);
  const readResult = secret => fetch(new URL(`output?task=${task}&wait_ms=3000&wait_for_completion=true`,url), {
    headers:{Authorization:`Bearer ${secret}`}, signal:AbortSignal.timeout(5000)
  });
  let response = await readResult(from);
  if (response.status === 401) response = await readResult(to);
  assert.equal(response.status,200);
  const result=await response.json();
  assert.equal(result.status,'completed',result.error);
  assert.deepEqual(JSON.parse(result.output),{visible:true,editable:true});
  assert.equal((await status(to)).status,200);
}
test('real mod: auth, settings entrypoints and UI token rotation', {timeout:20000}, async t => {
  assert.ok(token,'Set MINECRAFT_MCP_TOKEN');
  assert.equal((await status(token)).status,200);
  assert.equal((await status('wrong-token')).status,401);
  const next=randomBytes(32).toString('hex');
  try {
    const menu=JSON.parse(await execute(token,`console.log(mcp.mainThread(() => {
      const previous=Hud.getOpenScreen();
      let parent,screen;
      if (Client.getModLoader()==='Fabric') {
        if (!Client.isModLoaded('modmenu')) return {installed:false};
        const api=Java.type('com.terraformersmc.modmenu.ModMenu');
        parent=Java.type('com.terraformersmc.modmenu.api.ModMenuApi').createModsScreen(previous);
        screen=api.getConfigScreen('minecraft_mcp',parent);
      } else {
        parent=Hud.createScreen('Parent',false);
        const container=Java.type('net.neoforged.fml.ModList').get().getModContainerById('minecraft_mcp').get();
        const factory=Java.type('net.neoforged.neoforge.client.gui.IConfigScreenFactory');
        screen=container.getCustomExtension(factory.class).get().createScreen(container,parent);
      }
      try {
        openScreen(screen);
        const settings=Java.type('minecraft.mcp.SettingsScreen').class.isInstance(Hud.getOpenScreen());
        Java.from(screen.getButtonWidgets()).find(w=>w.getLabel().getString()==='Done').click(true);
        return {installed:true,settings,returned:parent.equals(Hud.getOpenScreen())};
      } finally { openScreen(previous); }
    }));`));
    if (menu.installed) assert.deepEqual(menu,{installed:true,settings:true,returned:true});
    else t.diagnostic('Mod Menu not installed; its integration check was skipped.');
    await applyToken(token,next);
    assert.equal((await status(token)).status,401);
    assert.equal(await execute(next, 'console.log("authenticated");'), 'authenticated\n');
  } finally {
    // Restore the starting credential even when the assertion above fails.
    if((await status(next)).status===200) {
      await applyToken(next,token);
    }
  }
});
