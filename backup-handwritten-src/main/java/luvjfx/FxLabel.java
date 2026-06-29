package luvjfx;

import javafx.scene.control.Label;

public final class FxLabel implements LabeledCaps<FxLabel, Label> {
    public final Label node;
    FxLabel(Label node) { this.node = node; }
    @Override public Label node() { return node; }
}
