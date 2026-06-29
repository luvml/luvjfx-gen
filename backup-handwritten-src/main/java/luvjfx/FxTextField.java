package luvjfx;

import javafx.event.*;
import javafx.scene.control.TextField;

public final class FxTextField implements TextInputCaps<FxTextField, TextField> {
    public final TextField node;
    FxTextField(TextField node) { this.node = node; }
    @Override public TextField node() { return node; }
    public FxTextField prefColumnCount(int n) { node.setPrefColumnCount(n); return this; }
    public FxTextField onAction(EventHandler<ActionEvent> h) { node.setOnAction(h); return this; }
}
