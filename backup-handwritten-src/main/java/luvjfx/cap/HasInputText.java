package luvjfx.cap;

import javafx.scene.control.TextInputControl;
import luvjfx.FxNodeOps;

public interface HasInputText<S extends HasInputText<S, N>, N extends TextInputControl> extends FxNodeOps<S, N> {
    default S text(String t) { node().setText(t); return self(); }
    default String text()    { return node().getText(); }
}
