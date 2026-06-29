package luvjfx;

import javafx.scene.control.TextInputControl;
import luvjfx.cap.*;

public interface TextInputCaps<S extends TextInputCaps<S, N>, N extends TextInputControl>
        extends RegionCaps<S, N>, HasInputText<S, N>, HasPromptText<S, N>, HasEditable<S, N> {}
