package com.ornavit.app;

import com.ornavit.ui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class Application {
    private Application() {
    }

    public static void start() {
        SwingUtilities.invokeLater(() -> {
            configureLookAndFeel();
            new MainFrame(new ApplicationContext()).setVisible(true);
        });
    }

    private static void configureLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException exception) {
            throw new IllegalStateException("The system look and feel could not be loaded.", exception);
        }
    }
}
