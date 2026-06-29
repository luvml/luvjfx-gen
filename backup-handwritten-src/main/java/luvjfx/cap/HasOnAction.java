package luvjfx.cap;

import javafx.event.*;
import javafx.scene.control.ButtonBase;
import luvjfx.FxNodeOps;

public interface HasOnAction<S extends HasOnAction<S, N>, N extends ButtonBase> extends FxNodeOps<S, N> {
    default S onAction(EventHandler<ActionEvent> h) { node().setOnAction(h); return self(); }
    default EventHandler<ActionEvent> onAction()    { return node().getOnAction(); }
}
