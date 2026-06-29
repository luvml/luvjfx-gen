package luvjfx;

import java.util.function.Consumer;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public final class Fx {
    private Fx() {}

    @SafeVarargs private static <W extends FxNodeOps<W, ?>> W cfg(W w, Consumer<? super W>... a) {
        for (var c : a) c.accept(w);
        return w;
    }

    public static <N extends Node> FxAny<N> fx(N node) { return new FxAny<>(node); }

    @SafeVarargs public static FxVBox vbox(Consumer<? super FxVBox>... a)                    { return cfg(new FxVBox(new VBox()), a); }
    @SafeVarargs public static FxHBox hbox(Consumer<? super FxHBox>... a)                    { return cfg(new FxHBox(new HBox()), a); }
    @SafeVarargs public static FxStackPane stack(Consumer<? super FxStackPane>... a)         { return cfg(new FxStackPane(new StackPane()), a); }
    @SafeVarargs public static FxBorderPane borderPane(Consumer<? super FxBorderPane>... a)  { return cfg(new FxBorderPane(new BorderPane()), a); }
    @SafeVarargs public static FxScrollPane scrollPane(Consumer<? super FxScrollPane>... a)  { return cfg(new FxScrollPane(new ScrollPane()), a); }

    @SafeVarargs public static FxLabel label(String text, Consumer<? super FxLabel>... a)    { return cfg(new FxLabel(new Label(text)), a); }
    @SafeVarargs public static FxButton button(String text, Consumer<? super FxButton>... a) { return cfg(new FxButton(new Button(text)), a); }
    @SafeVarargs public static FxTextField textField(Consumer<? super FxTextField>... a)     { return cfg(new FxTextField(new TextField()), a); }

    public static Scene scene(FxNodeOps<?, ? extends Parent> root)                     { return new Scene(root.node()); }
    public static Scene scene(FxNodeOps<?, ? extends Parent> root, double w, double h) { return new Scene(root.node(), w, h); }
    
    
}
