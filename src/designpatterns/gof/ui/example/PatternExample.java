package designpatterns.gof.ui.example;

import javax.swing.JComponent;

/** Adapter between a pattern implementation and its interactive Swing screen. */
public interface PatternExample {

    /** Explains which participants are used and what the user can observe. */
    String getImplementationExplanation();

    /** Creates a new interactive component for the example. */
    JComponent createComponent();
}
