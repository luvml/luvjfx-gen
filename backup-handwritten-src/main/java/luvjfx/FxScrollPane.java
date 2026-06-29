package luvjfx;

import javafx.scene.control.ScrollPane;

public final class FxScrollPane implements RegionCaps<FxScrollPane, ScrollPane> {
    public final ScrollPane node;
    FxScrollPane(ScrollPane node) { this.node = node; }
    @Override public ScrollPane node() { return node; }
    public FxScrollPane content(FxNodeOps<?, ?> c) { node.setContent(c.node()); return this; }
    public FxScrollPane fitToWidth(boolean b)  { node.setFitToWidth(b); return this; }
    public FxScrollPane fitToHeight(boolean b) { node.setFitToHeight(b); return this; }
}
