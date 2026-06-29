package luvjfx;

import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public final class FxVBox implements FxPane<FxVBox, VBox>, RegionCaps<FxVBox, VBox> {
    public final VBox node;
    FxVBox(VBox node) { this.node = node; }
    @Override public VBox node() { return node; }
    public FxVBox spacing(double s) { node.setSpacing(s); return this; }
    public FxVBox alignment(Pos p)  { node.setAlignment(p); return this; }
}
