package luvjfx.cap;

import javafx.scene.control.TextInputControl;
import luvjfx.FxNodeOps;

public interface HasPromptText<S extends HasPromptText<S, N>, N extends TextInputControl> extends FxNodeOps<S, N> {
    default S promptText(String t) { node().setPromptText(t); return self(); }
    default String promptText()    { return node().getPromptText(); }
}
