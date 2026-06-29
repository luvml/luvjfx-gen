package luvjfx.cap;

import javafx.scene.control.TextInputControl;
import luvjfx.FxNodeOps;

public interface HasEditable<S extends HasEditable<S, N>, N extends TextInputControl> extends FxNodeOps<S, N> {
    default S editable(boolean b) { node().setEditable(b); return self(); }
    default boolean editable()    { return node().isEditable(); }
}
