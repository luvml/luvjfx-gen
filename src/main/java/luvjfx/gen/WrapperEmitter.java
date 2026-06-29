package luvjfx.gen;

import com.squareup.javapoet.*;
import java.util.*;
import javax.lang.model.element.Modifier;

public final class WrapperEmitter {
    private WrapperEmitter() {}

    static JavaFile wrapper(FxType ft) {
        var c = ft.cls;
        var extra = Types.safeVars(c);
        var nodeType = Types.ownerType(c, extra);
        var self = ClassName.get(Poet.PKG, Names.wrapper(c));
        var selfType = extra.isEmpty() ? self : ParameterizedTypeName.get(self, extra.toArray(TypeName[]::new));
        var bundleArgs = new ArrayList<TypeName>();
        bundleArgs.add(selfType);
        bundleArgs.add(nodeType);
        bundleArgs.addAll(extra);
        var t = TypeSpec.classBuilder(Names.wrapper(c)).addModifiers(Modifier.PUBLIC, Modifier.FINAL);
        extra.forEach(t::addTypeVariable);
        t.addSuperinterface(ParameterizedTypeName.get(ClassName.get(Poet.PKG, Names.bundle(c)), bundleArgs.toArray(TypeName[]::new)))
            .addField(FieldSpec.builder(nodeType, "node", Modifier.PUBLIC, Modifier.FINAL).build())
            .addMethod(MethodSpec.constructorBuilder().addParameter(nodeType, "node").addStatement("this.node = node").build())
            .addMethod(MethodSpec.methodBuilder("node").addAnnotation(Override.class)
                .addModifiers(Modifier.PUBLIC).returns(nodeType).addStatement("return node").build());
        if (ft.fxPane) t.addSuperinterface(ParameterizedTypeName.get(Poet.FX_PANE, selfType, nodeType));
        return JavaFile.builder(Poet.PKG, t.build()).build();
    }
}
