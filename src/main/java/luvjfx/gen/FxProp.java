package luvjfx.gen;

import java.lang.reflect.*;

public record FxProp(String name, Class<?> owner, Method setter, Method getter, Method property) {
    Type valueType()  { return setter.getGenericParameterTypes()[0]; }
    Type getterType() { return getter == null ? null : getter.getGenericReturnType(); }
    Class<?> propertyType() { return property.getReturnType(); }
}
