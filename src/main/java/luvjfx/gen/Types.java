package luvjfx.gen;

import com.squareup.javapoet.*;
import java.lang.reflect.*;
import java.util.*;

public final class Types {
    private Types() {}

    static final String[] SAFE = {"T", "U", "V", "W"};

    static List<TypeVariableName> safeVars(Class<?> c) {
        var ps = c.getTypeParameters();
        var out = new ArrayList<TypeVariableName>();
        for (var i = 0; i < ps.length; i++) out.add(TypeVariableName.get(SAFE[i]));
        return out;
    }

    static Map<String, TypeName> subst(Class<?> c) {
        var ps = c.getTypeParameters();
        var m = new HashMap<String, TypeName>();
        for (var i = 0; i < ps.length; i++) m.put(ps[i].getName(), TypeVariableName.get(SAFE[i]));
        return m;
    }

    static TypeName ownerType(Class<?> c, List<TypeVariableName> vars) {
        return vars.isEmpty() ? ClassName.get(c)
            : ParameterizedTypeName.get(ClassName.get(c), vars.toArray(TypeName[]::new));
    }

    static TypeName type(Type t, Map<String, TypeName> s) {
        if (t instanceof ParameterizedType pt) {
            var args = pt.getActualTypeArguments();
            var names = new TypeName[args.length];
            for (var i = 0; i < args.length; i++) names[i] = type(args[i], s);
            return ParameterizedTypeName.get(ClassName.get((Class<?>) pt.getRawType()), names);
        }
        if (t instanceof TypeVariable<?> tv) return s.getOrDefault(tv.getName(), TypeVariableName.get(tv.getName()));
        if (t instanceof WildcardType wt) {
            if (wt.getLowerBounds().length > 0) return WildcardTypeName.supertypeOf(type(wt.getLowerBounds()[0], s));
            var up = wt.getUpperBounds();
            return up.length > 0 && up[0] != Object.class
                ? WildcardTypeName.subtypeOf(type(up[0], s)) : WildcardTypeName.subtypeOf(TypeName.OBJECT);
        }
        if (t instanceof GenericArrayType ga) return ArrayTypeName.of(type(ga.getGenericComponentType(), s));
        return TypeName.get(t);
    }
}
