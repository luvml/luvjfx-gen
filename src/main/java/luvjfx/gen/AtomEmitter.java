package luvjfx.gen;

import com.squareup.javapoet.*;
import java.util.*;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javax.lang.model.element.Modifier;

public final class AtomEmitter {
    private AtomEmitter() {}

    static final ClassName OBSERVABLE = ClassName.get("javafx.beans.value", "ObservableValue");
    static final ClassName PROPERTY   = ClassName.get("javafx.beans.property", "Property");
    static final ClassName NUMBER     = ClassName.get("java.lang", "Number");

    static JavaFile atom(Atom a) {
        var owner = a.owner();
        var self = ClassName.get(Poet.CAP_PKG, a.name());
        var extra = Types.safeVars(owner);
        var n = Poet.nVar(owner, extra);
        var s = Poet.selfVar(self, n, extra);
        var subst = Types.subst(owner);
        var p = a.prop();
        var raw = p.setter().getParameterTypes()[0];
        var t = TypeSpec.interfaceBuilder(a.name())
            .addModifiers(Modifier.PUBLIC)
            .addTypeVariable(s).addTypeVariable(n);
        extra.forEach(t::addTypeVariable);
        t.addSuperinterface(ParameterizedTypeName.get(Poet.FX_NODE_OPS, s, n))
            .addMethod(setter(p, s, Types.type(p.valueType(), subst), "v"));
        if (Node.class.isAssignableFrom(raw)) t.addMethod(nodeOverload(p, s, raw));
        if (raw == Insets.class)              t.addMethod(insetsOverload(p, s));
        if (javafx.beans.property.Property.class.isAssignableFrom(p.propertyType())) {
            var boxed = Types.type(p.valueType(), subst).box();
            t.addMethod(bindOneWay(p, s, boxed));
            t.addMethod(bindBidi(p, s, boxed, numeric(p.propertyType())));
        }
        if (p.getter() != null)               t.addMethod(getter(p, subst));
        return JavaFile.builder(Poet.CAP_PKG, t.build()).build();
    }

    static boolean numeric(Class<?> pt) {
        return javafx.beans.property.IntegerProperty.class.isAssignableFrom(pt)
            || javafx.beans.property.LongProperty.class.isAssignableFrom(pt)
            || javafx.beans.property.FloatProperty.class.isAssignableFrom(pt)
            || javafx.beans.property.DoubleProperty.class.isAssignableFrom(pt);
    }

    static MethodSpec bindOneWay(FxProp p, TypeVariableName s, TypeName boxed) {
        return MethodSpec.methodBuilder(Names.method(p.name()))
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT).returns(s)
            .addParameter(ParameterizedTypeName.get(OBSERVABLE, WildcardTypeName.subtypeOf(boxed)), "v")
            .addStatement("node().$L().bind(v)", p.property().getName())
            .addStatement("return self()").build();
    }

    static MethodSpec bindBidi(FxProp p, TypeVariableName s, TypeName boxed, boolean numeric) {
        var arg = numeric ? (TypeName) NUMBER : boxed;
        return MethodSpec.methodBuilder(Names.method(p.name()) + "Bidi")
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT).returns(s)
            .addParameter(ParameterizedTypeName.get(PROPERTY, arg), "v")
            .addStatement("node().$L().bindBidirectional(v)", p.property().getName())
            .addStatement("return self()").build();
    }

    static MethodSpec setter(FxProp p, TypeVariableName s, TypeName param, String arg) {
        return MethodSpec.methodBuilder(Names.method(p.name()))
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT).returns(s)
            .addParameter(param, arg)
            .addStatement("node().$L($L)", p.setter().getName(), arg)
            .addStatement("return self()").build();
    }

    static MethodSpec nodeOverload(FxProp p, TypeVariableName s, Class<?> raw) {
        var param = ParameterizedTypeName.get(Poet.FX_NODE_OPS,
            WildcardTypeName.subtypeOf(TypeName.OBJECT), WildcardTypeName.subtypeOf(ClassName.get(raw)));
        return MethodSpec.methodBuilder(Names.method(p.name()))
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT).returns(s)
            .addParameter(param, "v")
            .addStatement("node().$L(v.node())", p.setter().getName())
            .addStatement("return self()").build();
    }

    static MethodSpec insetsOverload(FxProp p, TypeVariableName s) {
        return MethodSpec.methodBuilder(Names.method(p.name()))
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT).returns(s)
            .addParameter(TypeName.DOUBLE, "v")
            .addStatement("node().$L(new $T(v))", p.setter().getName(), ClassName.get(Insets.class))
            .addStatement("return self()").build();
    }

    static MethodSpec getter(FxProp p, Map<String, TypeName> subst) {
        return MethodSpec.methodBuilder(Names.method(p.name()))
            .addModifiers(Modifier.PUBLIC, Modifier.DEFAULT)
            .returns(Types.type(p.getterType(), subst))
            .addStatement("return node().$L()", p.getter().getName()).build();
    }
}
