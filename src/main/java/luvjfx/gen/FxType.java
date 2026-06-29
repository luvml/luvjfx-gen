package luvjfx.gen;

import java.util.*;

public final class FxType {
    final Class<?> cls;
    Class<?> superInScope;
    boolean fxPane;
    final List<Atom> atoms = new ArrayList<>();

    FxType(Class<?> cls) { this.cls = cls; }
}
