package luvjfx.cap;

import javafx.scene.control.Labeled;
import luvjfx.FxNodeOps;

public interface HasText<S extends HasText<S, N>, N extends Labeled> extends FxNodeOps<S, N> {
    default S text(String t)  { node().setText(t); return self(); }
    default String text()     { return node().getText(); }
}
