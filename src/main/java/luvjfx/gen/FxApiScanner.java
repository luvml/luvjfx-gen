package luvjfx.gen;

import java.lang.reflect.*;
import java.util.*;
import javafx.beans.value.ObservableValue;
import javafx.scene.layout.Pane;

public final class FxApiScanner {
    final Set<String> skip;
    final Set<Class<?>> noFxPane;

    FxApiScanner(Set<String> skip, Set<Class<?>> noFxPane) { this.skip = skip; this.noFxPane = noFxPane; }

    ApiModel scan(List<Class<?>> seeds, Class<?> floor) {
        var m = new ApiModel();
        m.seeds.addAll(seeds);
        var scope = new LinkedHashSet<Class<?>>();
        for (var seed : seeds)
            for (var c = seed; c != null && floor.isAssignableFrom(c); c = c.getSuperclass())
                scope.add(c);
        var ordered = new ArrayList<>(scope);
        ordered.sort(Comparator.comparingInt(FxApiScanner::depth));
        for (var c : ordered) {
            var t = new FxType(c);
            t.superInScope = nearestInScope(c, scope);
            t.fxPane = Pane.class.isAssignableFrom(c) && !noFxPane.contains(c);
            m.types.put(c, t);
        }
        resolveAtoms(m);
        return m;
    }

    static int depth(Class<?> c) { var d = 0; for (var x = c; x != null; x = x.getSuperclass()) d++; return d; }

    Class<?> nearestInScope(Class<?> c, Set<Class<?>> scope) {
        for (var s = c.getSuperclass(); s != null; s = s.getSuperclass())
            if (scope.contains(s)) return s;
        return null;
    }

    void resolveAtoms(ApiModel m) {
        var props = new LinkedHashMap<FxType, List<FxProp>>();
        var groups = new LinkedHashMap<String, List<FxProp>>();
        for (var t : m.types.values()) {
            var ps = declaredProps(t.cls);
            props.put(t, ps);
            for (var p : ps) groups.computeIfAbsent("Has" + Names.cap(p.name()), k -> new ArrayList<>()).add(p);
        }
        var names = new IdentityHashMap<FxProp, String>();
        for (var e : groups.entrySet()) {
            var collide = e.getValue().size() > 1;
            for (var p : e.getValue())
                names.put(p, collide ? e.getKey() + p.owner().getSimpleName() : e.getKey());
        }
        for (var t : m.types.values())
            for (var p : props.get(t)) {
                var a = new Atom(names.get(p), p);
                t.atoms.add(a);
                m.allAtoms.add(a);
            }
    }

    List<FxProp> declaredProps(Class<?> c) {
        var out = new ArrayList<FxProp>();
        for (var m : c.getDeclaredMethods()) {
            if (m.getParameterCount() != 0 || m.isSynthetic()) continue;
            var mod = m.getModifiers();
            if (!Modifier.isPublic(mod) || Modifier.isStatic(mod)) continue;
            var mn = m.getName();
            if (!mn.endsWith("Property") || mn.length() <= 8) continue;
            if (!ObservableValue.class.isAssignableFrom(m.getReturnType())) continue;
            var prop = mn.substring(0, mn.length() - 8);
            prop = Character.toLowerCase(prop.charAt(0)) + prop.substring(1);
            if (skip.contains(prop)) continue;
            var setter = setter(c, prop);
            if (setter == null) continue;
            out.add(new FxProp(prop, c, setter, getter(c, prop), m));
        }
        out.sort(Comparator.comparing(FxProp::name));
        return out;
    }

    Method setter(Class<?> c, String prop) {
        var want = "set" + Names.cap(prop);
        for (var m : c.getDeclaredMethods())
            if (m.getName().equals(want) && m.getParameterCount() == 1
                && Modifier.isPublic(m.getModifiers()) && !Modifier.isStatic(m.getModifiers())
                && !m.isAnnotationPresent(Deprecated.class))
                return m;
        return null;
    }

    Method getter(Class<?> c, String prop) {
        var g = "get" + Names.cap(prop);
        var is = "is" + Names.cap(prop);
        for (var m : c.getDeclaredMethods())
            if (m.getParameterCount() == 0 && Modifier.isPublic(m.getModifiers()) && !Modifier.isStatic(m.getModifiers())
                && (m.getName().equals(g) || m.getName().equals(is)))
                return m;
        return null;
    }
}
