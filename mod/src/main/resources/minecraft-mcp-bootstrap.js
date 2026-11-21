(() => {
  const ctx = context.getCtx().getContext();
  // Use the Graal classes that own this context, including when CE isolates its JS engine.
  const Source = ctx.getClass().getClassLoader().loadClass('org.graalvm.polyglot.Source').static;
  ctx.eval(Source.newBuilder('js', event.getString('runtime'), 'mcp-runtime.js')
    .internal(true).buildLiteral());
  // A file-backed Source supplies structured locations without reading from disk.
  ctx.eval(Source.newBuilder('js', event.getObject('sourceFile'))
    .content(event.getString('code')).name(event.getString('scriptName')).buildLiteral());
})();
