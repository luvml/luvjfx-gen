package luvjfx.gen;

import java.nio.file.Files;
import java.util.*;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.*;
import javafx.scene.text.Text;

public final class CodeGenerator {
    private CodeGenerator() {}

    static final Set<String> SKIP = Set.of("id", "style", "disable", "visible", "opacity");
    static final Set<Class<?>> NO_FXPANE = Set.of(BorderPane.class);
    static final List<Class<?>> SEEDS = List.of(
        VBox.class, HBox.class, StackPane.class, BorderPane.class,
        GridPane.class, FlowPane.class, TilePane.class, AnchorPane.class, ScrollPane.class,
        Label.class, Button.class, ToggleButton.class, RadioButton.class, CheckBox.class,
        Hyperlink.class, MenuButton.class, SplitMenuButton.class, ColorPicker.class, DatePicker.class,
        TextField.class, PasswordField.class, TextArea.class,
        Slider.class, ProgressBar.class, ProgressIndicator.class, ScrollBar.class, Separator.class,
        TitledPane.class, TabPane.class, Accordion.class, SplitPane.class, Pagination.class,
        ToolBar.class, MenuBar.class,
        ComboBox.class, ChoiceBox.class, ListView.class, TableView.class, TreeView.class,
        TreeTableView.class, Spinner.class,
        Rectangle.class, Circle.class, Ellipse.class, Line.class, Polygon.class, Polyline.class,
        Arc.class, Text.class, ImageView.class, Canvas.class);

    public static void main(String[] args) throws Exception {
        var explicit = args.length > 0;
        var srcRoot = java.nio.file.Path.of(explicit ? args[0] : "../luvjfx/src/main/java");
        if (!explicit && !Files.exists(srcRoot.resolve("luvjfx/FxNodeOps.java")))
            throw new IllegalStateException("default target is not the luvjfx module (missing luvjfx/FxNodeOps.java): "
                + srcRoot.toAbsolutePath() + " — pass an explicit target dir to override");
        Files.createDirectories(srcRoot);
        var model = new FxApiScanner(SKIP, NO_FXPANE).scan(SEEDS, Node.class);
        for (var a : model.allAtoms)        AtomEmitter.atom(a).writeTo(srcRoot);
        for (var t : model.types.values())  BundleEmitter.bundle(t, model).writeTo(srcRoot);
        for (var c : model.seeds)           WrapperEmitter.wrapper(model.types.get(c)).writeTo(srcRoot);
        FactoryEmitter.factory(model.seeds).writeTo(srcRoot);
        System.out.println("atoms=" + model.allAtoms.size()
            + " bundles=" + model.types.size()
            + " wrappers=" + model.seeds.size()
            + " -> " + srcRoot.toAbsolutePath());
    }
}
