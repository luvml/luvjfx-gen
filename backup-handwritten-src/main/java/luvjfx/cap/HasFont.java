package luvjfx.cap;

import javafx.scene.control.Labeled;
import javafx.scene.text.Font;
import luvjfx.FxNodeOps;

public interface HasFont<S extends HasFont<S, N>, N extends Labeled> extends FxNodeOps<S, N> {
    default S font(Font f) { node().setFont(f); return self(); }
    default Font font()    { return node().getFont(); }
}
