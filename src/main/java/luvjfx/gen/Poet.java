package luvjfx.gen;

import com.squareup.javapoet.*;
import java.util.*;

public final class Poet {
    private Poet() {}

    static final ClassName FX_NODE_OPS = ClassName.get("luvjfx", "FxNodeOps");
    static final ClassName FX_PANE     = ClassName.get("luvjfx", "FxPane");
    static final String CAP_PKG = "luvjfx.cap";
    static final String PKG     = "luvjfx";

    static TypeVariableName nVar(Class<?> owner, List<TypeVariableName> ownerVars) {
        return TypeVariableName.get("N", Types.ownerType(owner, ownerVars));
    }

    static TypeVariableName selfVar(ClassName self, TypeVariableName n, List<TypeVariableName> extra) {
        var args = new ArrayList<TypeName>();
        args.add(TypeVariableName.get("S"));
        args.add(n);
        args.addAll(extra);
        return TypeVariableName.get("S", ParameterizedTypeName.get(self, args.toArray(TypeName[]::new)));
    }

    static TypeName parameterize(ClassName cn, TypeVariableName s, TypeVariableName n,
                                 List<TypeVariableName> extra, int extraCount) {
        var args = new ArrayList<TypeName>();
        args.add(s);
        args.add(n);
        for (var i = 0; i < extraCount && i < extra.size(); i++) args.add(extra.get(i));
        return ParameterizedTypeName.get(cn, args.toArray(TypeName[]::new));
    }
}
