# luvjfx-gen

**The code generator that produces [luvjfx](https://github.com/luvml/luvjfx)'s machine-generated JavaFX wrapper classes, by reflecting over the JavaFX API itself, using JavaPoet.**

```xml
<dependency>
    <groupId>io.github.luvml</groupId>
    <artifactId>luvjfx-gen</artifactId>
    <version>1.0</version>
</dependency>
```

**Requires:** JDK 21+, JavaFX · depends on [luvjfx](https://github.com/luvml/luvjfx)

## What it does

luvjfx's wrapper classes (one per JavaFX node type, one fluent method per JavaFX property) are not hand-written — `FxApiScanner` walks the real JavaFX class hierarchy starting from a set of seed types, and the result is emitted as source through JavaPoet:

- **`FxApiScanner`** — reflects over the JavaFX node/property API from a set of seed classes, building a model of every atom (property), bundle (grouped properties) and wrapper (node type) to generate.
- **`AtomEmitter` / `BundleEmitter` / `WrapperEmitter` / `FactoryEmitter`** — turn that model into the actual generated Java source.

This is what keeps luvjfx's coverage exhaustive and re-runnable against a new JavaFX release, rather than hand-curated and always one release behind.

## Running it

This is a development tool for maintaining luvjfx itself, not a runtime dependency of anything built with luvjfx.

```bash
mvn compile exec:java -Dexec.mainClass=luvjfx.gen.CodeGenerator
```

By default it writes into `../luvjfx/src/main/java`, i.e. it expects to be run from a checkout laid out as a sibling of the `luvjfx` module (as in the [luvml org](https://github.com/luvml)'s repo layout). Pass an explicit path as the first argument to target somewhere else.

## Related Projects

- **[luvjfx](https://github.com/luvml/luvjfx)** — the library whose wrapper classes this generates
- **[gen](https://github.com/luvml/gen)** — the equivalent generator for [luvml](https://github.com/luvml/luvml), from a hand-maintained HTML spec instead of reflection

## License

Apache License 2.0 — see [LICENSE](LICENSE).
