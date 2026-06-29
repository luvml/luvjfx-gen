package luvjfx.gen;

import com.squareup.javapoet.*;
import java.lang.reflect.ParameterizedType;
import java.util.*;
import javax.lang.model.element.Modifier;

public final class BundleEmitter {
    private BundleEmitter() {}

    static JavaFile bundle(FxType ft, ApiModel m) {
        var c = ft.cls;
        var self = ClassName.get(Poet.PKG, Names.bundle(c));
        var extra = Types.safeVars(c);
        var subst = Types.subst(c);
        var n = Poet.nVar(c, extra);
        var s = Poet.selfVar(self, n, extra);
        var supers = new ArrayList<TypeName>();
        if (ft.superInScope != null) {
            var args = new ArrayList<TypeName>(List.of(s, n));
            if (c.getGenericSuperclass() instanceof ParameterizedType pt)
                for (var arg : pt.getActualTypeArguments()) args.add(Types.type(arg, subst));
            supers.add(ParameterizedTypeName.get(ClassName.get(Poet.PKG, Names.bundle(ft.superInScope)), args.toArray(TypeName[]::new)));
        }
        for (var a : ft.atoms)
            supers.add(Poet.parameterize(ClassName.get(Poet.CAP_PKG, a.name()), s, n, extra, a.owner().getTypeParameters().length));
        if (supers.isEmpty())
            supers.add(ParameterizedTypeName.get(Poet.FX_NODE_OPS, s, n));
        var t = TypeSpec.interfaceBuilder(Names.bundle(c))
            .addModifiers(Modifier.PUBLIC)
            .addTypeVariable(s).addTypeVariable(n);
        extra.forEach(t::addTypeVariable);
        supers.forEach(t::addSuperinterface);
        return JavaFile.builder(Poet.PKG, t.build()).build();
    }
}
