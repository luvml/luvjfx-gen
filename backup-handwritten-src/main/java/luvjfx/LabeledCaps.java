package luvjfx;

import javafx.scene.control.Labeled;
import luvjfx.cap.*;

public interface LabeledCaps<S extends LabeledCaps<S, N>, N extends Labeled>
        extends RegionCaps<S, N>, HasText<S, N>, HasGraphic<S, N>, HasFont<S, N> {}
