package luvjfx.cap;

import javafx.scene.Node;
import javafx.scene.control.Labeled;
import luvjfx.FxNodeOps;

public interface HasGraphic<S extends HasGraphic<S, N>, N extends Labeled> extends FxNodeOps<S, N> {
    default S graphic(Node g) { node().setGraphic(g); return self(); }
    default Node graphic()    { return node().getGraphic(); }
}
