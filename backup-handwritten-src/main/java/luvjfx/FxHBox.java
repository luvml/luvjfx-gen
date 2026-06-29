package luvjfx;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public final class FxHBox implements FxPane<FxHBox, HBox>, RegionCaps<FxHBox, HBox> {
    public final HBox node;
    FxHBox(HBox node) { this.node = node; }
    @Override public HBox node() { return node; }
    public FxHBox spacing(double s) { node.setSpacing(s); return this; }
    public FxHBox alignment(Pos p)  { node.setAlignment(p); return this; }
}
