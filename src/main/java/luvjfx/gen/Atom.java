package luvjfx.gen;

public record Atom(String name, FxProp prop) {
    Class<?> owner() { return prop.owner(); }
}
