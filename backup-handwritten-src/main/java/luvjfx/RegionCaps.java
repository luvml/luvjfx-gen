package luvjfx;

import javafx.scene.layout.Region;
import luvjfx.cap.*;

public interface RegionCaps<S extends RegionCaps<S, N>, N extends Region>
        extends HasPadding<S, N>, HasSize<S, N> {}
