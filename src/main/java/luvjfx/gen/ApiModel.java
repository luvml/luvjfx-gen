package luvjfx.gen;

import java.util.*;

public final class ApiModel {
    final Map<Class<?>, FxType> types = new LinkedHashMap<>();
    final List<Class<?>> seeds = new ArrayList<>();
    final List<Atom> allAtoms = new ArrayList<>();
}
