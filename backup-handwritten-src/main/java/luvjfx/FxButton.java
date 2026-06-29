package luvjfx;

import javafx.scene.control.Button;

public final class FxButton implements ButtonBaseCaps<FxButton, Button> {
    public final Button node;
    FxButton(Button node) { this.node = node; }
    @Override public Button node() { return node; }
    public FxButton defaultButton(boolean b) { node.setDefaultButton(b); return this; }
    public FxButton cancelButton(boolean b)  { node.setCancelButton(b); return this; }
}
