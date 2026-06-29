package luvjfx.cap;

import javafx.scene.layout.Region;
import luvjfx.FxNodeOps;

public interface HasSize<S extends HasSize<S, N>, N extends Region> extends FxNodeOps<S, N> {
    default S prefSize(double w, double h) { node().setPrefSize(w, h); return self(); }
    default S minSize(double w, double h)  { node().setMinSize(w, h); return self(); }
    default S maxSize(double w, double h)  { node().setMaxSize(w, h); return self(); }
}
