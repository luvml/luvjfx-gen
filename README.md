# luvjfx-gen

**The code generator that produces [luvjfx](https://github.com/luvml/luvjfx)'s machine-generated JavaFX wrapper classes, by reflecting over the JavaFX API itself, using JavaPoet.**

**You do not need this to use luvjfx.** It is the tool its maintainers run when JavaFX gets a new release. To build a JavaFX UI, go to [luvjfx](https://github.com/luvml/luvjfx).

**Requires:** JDK 23+, because it reflects over JavaFX 25.0.2 · depends on [luvjfx](https://github.com/luvml/luvjfx). Released as `io.github.luvml:luvjfx-gen:1.0`, the state that generated luvjfx 1.0.

## What it does

luvjfx's wrapper classes (one per JavaFX node type, one fluent method per JavaFX property) are not hand-written — `FxApiScanner` walks the real JavaFX class hierarchy starting from a set of seed types, and the result is emitted as source through JavaPoet. For JavaFX 25.0.2 that is 367 property interfaces and 51 wrappers:

- **`FxApiScanner`** — reflects over the JavaFX node/property API from a set of seed classes, building a model of every atom (property), bundle (grouped properties) and wrapper (node type) to generate.
- **`AtomEmitter` / `BundleEmitter` / `WrapperEmitter` / `FactoryEmitter`** — turn that model into the actual generated Java source.

This is what keeps luvjfx's coverage exhaustive and re-runnable against a new JavaFX release, rather than hand-curated and always one release behind.

## Running it

This is a development tool for maintaining luvjfx itself, not a runtime dependency of anything built with luvjfx.

```bash
mvn compile exec:java -Dexec.mainClass=luvjfx.gen.CodeGenerator
```

To cover another control, add its class to `SEEDS` in `CodeGenerator` and run it again. By default it writes into `../luvjfx/src/main/java`, i.e. it expects to be run from a checkout laid out as a sibling of the `luvjfx` module (as in the [luvml org](https://github.com/luvml)'s repo layout). Pass an explicit path to target somewhere else: `-Dexec.args=gen-out` writes into `gen-out/`, so a new JavaFX release can be tried without touching luvjfx. The small project in `verify/` compiles that folder on its own, once you have copied luvjfx's three hand-written classes (`FxNodeOps`, `FxPane`, `FxAny`) into `gen-out/luvjfx/`.

## Related Projects

- **[luvjfx](https://github.com/luvml/luvjfx)** — the library whose wrapper classes this generates
- **[gen](https://github.com/luvml/gen)** — the equivalent generator for [luvml](https://github.com/luvml/luvml), from a hand-maintained HTML spec instead of reflection

## License

Apache License 2.0 — see [LICENSE](LICENSE).
