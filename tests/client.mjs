import assert from 'node:assert/strict';
import { fileURLToPath } from 'node:url';
import { Client } from '@modelcontextprotocol/sdk/client/index.js';
import { StdioClientTransport } from '@modelcontextprotocol/sdk/client/stdio.js';

export const root = fileURLToPath(new URL('../', import.meta.url));

export async function connectClient(name, {cwd, server = root + 'src/server.mjs'} = {}) {
  const client = new Client({name, version:'1.0.0'});
  const env = Object.fromEntries(['MINECRAFT_MCP_URL', 'MINECRAFT_MCP_TOKEN']
    .filter(key => process.env[key]).map(key => [key, process.env[key]]));
  await client.connect(new StdioClientTransport({command:process.execPath, args:[server], cwd, env, stderr:'pipe'}));
  async function call(name, args = {}) {
    const result = await client.callTool({name, arguments:args});
    if (result.isError) assert.fail(JSON.stringify(result.content));
    return result;
  }
  async function json(name, args) {
    const result = await call(name, args);
    return JSON.parse(result.content.find(item => item.type === 'text').text);
  }
  return {client, call, json};
}
