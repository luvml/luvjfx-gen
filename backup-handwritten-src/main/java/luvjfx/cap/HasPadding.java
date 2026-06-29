package luvjfx.cap;

import javafx.geometry.Insets;
import javafx.scene.layout.Region;
import luvjfx.FxNodeOps;

public interface HasPadding<S extends HasPadding<S, N>, N extends Region> extends FxNodeOps<S, N> {
    default S padding(Insets i) { node().setPadding(i); return self(); }
    default S padding(double a) { node().setPadding(new Insets(a)); return self(); }
    default Insets padding()    { return node().getPadding(); }
}
