package luvjfx.gen;

import com.squareup.javapoet.*;
import java.util.*;
import java.util.function.Consumer;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Labeled;
import javafx.scene.control.TextInputControl;
import javafx.scene.text.Text;
import javax.lang.model.element.Modifier;

public final class FactoryEmitter {
    private FactoryEmitter() {}

    static final Map<String, String> NAME = Map.of("VBox", "vbox", "HBox", "hbox", "StackPane", "stack");

    static String factoryName(Class<?> c) {
        var sn = c.getSimpleName();
        return NAME.getOrDefault(sn, Character.toLowerCase(sn.charAt(0)) + sn.substring(1));
    }

    static JavaFile factory(List<Class<?>> wrappers) {
        var fx = TypeSpec.classBuilder("Fx").addModifiers(Modifier.PUBLIC, Modifier.FINAL)
            .addMethod(MethodSpec.constructorBuilder().addModifiers(Modifier.PRIVATE).build())
            .addMethod(cfg()).addMethod(fxMethod()).addMethod(scene(false)).addMethod(scene(true));
        for (var c : wrappers) factories(c).forEach(fx::addMethod);
        return JavaFile.builder(Poet.PKG, fx.build()).build();
    }

    static List<MethodSpec> factories(Class<?> c) {
        var out = new ArrayList<MethodSpec>();
        var vars = Types.safeVars(c);
        var fx = ClassName.get(Poet.PKG, Names.wrapper(c));
        var owner = ClassName.get(c);
        var name = factoryName(c);
        if (!vars.isEmpty()) {
            if (hasCtor(c, false)) out.add(generic(name, fx, owner, vars));
        } else {
            if (textBearing(c) && hasCtor(c, true)) out.add(simple(name, fx, owner, "text"));
            if (hasCtor(c, false))                  out.add(simple(name, fx, owner, null));
        }
        if (out.isEmpty()) System.out.println("  warn: no factory for " + c.getSimpleName() + " (no usable constructor)");
        return out;
    }

    static boolean textBearing(Class<?> c) {
        return Labeled.class.isAssignableFrom(c) || TextInputControl.class.isAssignableFrom(c) || Text.class.isAssignableFrom(c);
    }

    static MethodSpec simple(String name, ClassName fx, ClassName owner, String str) {
        var b = base(name, fx).returns(fx);
        if (str != null) b.addParameter(ClassName.get(String.class), str);
        b.addParameter(ArrayTypeName.of(consumer(fx)), "a").varargs();
        if (str != null) b.addStatement("return cfg(new $T(new $T($L)), a)", fx, owner, str);
        else             b.addStatement("return cfg(new $T(new $T()), a)", fx, owner);
        return b.build();
    }

    static MethodSpec generic(String name, ClassName fx, ClassName owner, List<TypeVariableName> vars) {
        var fxT = ParameterizedTypeName.get(fx, vars.toArray(TypeName[]::new));
        var args = String.join(", ", vars.stream().map(v -> v.name).toList());
        var b = base(name, fxT).returns(fxT);
        vars.forEach(b::addTypeVariable);
        for (var i = 0; i < vars.size(); i++)
            b.addParameter(ParameterizedTypeName.get(ClassName.get(Class.class), vars.get(i)),
                vars.size() == 1 ? "type" : "type" + i);
        b.addParameter(ArrayTypeName.of(consumer(fxT)), "a").varargs();
        return b.addStatement("return cfg(new $T<$L>(new $T<$L>()), a)", fx, args, owner, args).build();
    }

    static MethodSpec.Builder base(String name, TypeName fx) {
        return MethodSpec.methodBuilder(name).addAnnotation(SafeVarargs.class).addModifiers(Modifier.PUBLIC, Modifier.STATIC);
    }

    static TypeName consumer(TypeName w) {
        return ParameterizedTypeName.get(ClassName.get(Consumer.class), WildcardTypeName.supertypeOf(w));
    }

    static MethodSpec cfg() {
        var w = TypeVariableName.get("W", ParameterizedTypeName.get(Poet.FX_NODE_OPS,
            TypeVariableName.get("W"), WildcardTypeName.subtypeOf(TypeName.OBJECT)));
        return MethodSpec.methodBuilder("cfg").addAnnotation(SafeVarargs.class)
            .addModifiers(Modifier.PRIVATE, Modifier.STATIC).addTypeVariable(w).returns(w)
            .addParameter(w, "w").addParameter(ArrayTypeName.of(consumer(w)), "a").varargs()
            .beginControlFlow("for (var c : a)").addStatement("c.accept(w)").endControlFlow()
            .addStatement("return w").build();
    }

    static MethodSpec fxMethod() {
        var n = TypeVariableName.get("N", ClassName.get(Node.class));
        var any = ClassName.get(Poet.PKG, "FxAny");
        return MethodSpec.methodBuilder("fx").addModifiers(Modifier.PUBLIC, Modifier.STATIC)
            .addTypeVariable(n).returns(ParameterizedTypeName.get(any, n))
            .addParameter(n, "node").addStatement("return new $T<>(node)", any).build();
    }

    static MethodSpec scene(boolean sized) {
        var root = ParameterizedTypeName.get(Poet.FX_NODE_OPS,
            WildcardTypeName.subtypeOf(TypeName.OBJECT), WildcardTypeName.subtypeOf(ClassName.get(Parent.class)));
        var b = MethodSpec.methodBuilder("scene").addModifiers(Modifier.PUBLIC, Modifier.STATIC)
            .returns(ClassName.get(Scene.class)).addParameter(root, "root");
        if (sized) return b.addParameter(TypeName.DOUBLE, "w").addParameter(TypeName.DOUBLE, "h")
            .addStatement("return new $T(root.node(), w, h)", ClassName.get(Scene.class)).build();
        return b.addStatement("return new $T(root.node())", ClassName.get(Scene.class)).build();
    }

    static boolean hasCtor(Class<?> c, boolean str) {
        for (var ct : c.getConstructors())
            if (str ? (ct.getParameterCount() == 1 && ct.getParameterTypes()[0] == String.class)
                    : ct.getParameterCount() == 0) return true;
        return false;
    }
}
