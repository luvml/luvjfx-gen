package luvjfx;

import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

public final class FxStackPane implements FxPane<FxStackPane, StackPane>, RegionCaps<FxStackPane, StackPane> {
    public final StackPane node;
    FxStackPane(StackPane node) { this.node = node; }
    @Override public StackPane node() { return node; }
    public FxStackPane alignment(Pos p) { node.setAlignment(p); return this; }
}
