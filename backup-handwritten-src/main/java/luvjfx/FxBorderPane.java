package luvjfx;

import javafx.scene.layout.BorderPane;

public final class FxBorderPane implements RegionCaps<FxBorderPane, BorderPane> {
    public final BorderPane node;
    FxBorderPane(BorderPane node) { this.node = node; }
    @Override public BorderPane node() { return node; }

    public FxBorderPane center(FxNodeOps<?, ?> c) { node.setCenter(c.node()); return this; }
    public FxBorderPane top(FxNodeOps<?, ?> c)    { node.setTop(c.node()); return this; }
    public FxBorderPane bottom(FxNodeOps<?, ?> c) { node.setBottom(c.node()); return this; }
    public FxBorderPane left(FxNodeOps<?, ?> c)   { node.setLeft(c.node()); return this; }
    public FxBorderPane right(FxNodeOps<?, ?> c)  { node.setRight(c.node()); return this; }
}
