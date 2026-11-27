(() => {
  Error.stackTraceLimit = 100;
  const job = event.getObject('job');
  const threads = Java.type('minecraft.mcp.ScriptThreads');
  job.attach(context.getCtx());

  function format(x) {
    if (typeof x === 'string') return x;
    try { return JSON.stringify(x) ?? String(x); }
    catch { return String(x); }
  }

  function runSync(name, fn, dispatch) {
    if (typeof fn !== 'function') throw new TypeError(`${name} expects a function`);
    let out;
    dispatch(() => {
      try { const value = fn(); out = () => value; }
      catch (e) { out = () => { throw e; }; }
    });
    return out();
  }

  globalThis.console = Object.freeze(Object.fromEntries(['log', 'info', 'warn', 'error', 'debug'].map(k =>
    [k, (...args) => job.write((k === 'log' ? '' : `[${k}] `) + args.map(format).join(' '))])));
  globalThis.print = (...args) => console.log(...args);

  globalThis.mcp = Object.freeze({
    args: JSON.parse(event.getString('args')),
    track: (obj, method = 'unregister') => { job.track(obj, method); return obj; },
    // await=true yields GraalJS's context lock while Minecraft runs this callback.
    mainThread: fn => runSync('mcp.mainThread', fn, cb => Client.runOnMainThread(JavaWrapper.methodToJava(cb), true, 5000)),
    serverThread: fn => runSync('mcp.serverThread', fn, cb => {
      const server = threads.server();
      if (server === null) throw new Error('No integrated server is running');
      if (threads.isServerThread(server)) cb();
      else threads.runOnServer(server, JavaWrapper.methodToJava(cb));
    })
  });
})();
