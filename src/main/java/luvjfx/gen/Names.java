package luvjfx.gen;

import java.util.*;

public final class Names {
    private Names() {}

    static final Set<String> RESERVED = Set.of(
        "abstract","assert","boolean","break","byte","case","catch","char","class","const",
        "continue","default","do","double","else","enum","extends","final","finally","float",
        "for","goto","if","implements","import","instanceof","int","interface","long","native",
        "new","package","private","protected","public","return","short","static","strictfp",
        "super","switch","synchronized","this","throw","throws","transient","try","void",
        "volatile","while","true","false","null");

    public static String cap(String s) { return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1); }

    public static String method(String prop) { return RESERVED.contains(prop) ? prop + "_" : prop; }

    public static String bundle(Class<?> c) { return c.getSimpleName() + "Caps"; }

    public static String wrapper(Class<?> c) { return "Fx" + c.getSimpleName(); }
}
