package com.ornavit.ui.component;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

public final class StatusBar extends JLabel {
    public StatusBar() {
        super("Not connected");
        setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
    }

    public void showMessage(String message) {
        setText(message);
    }
}
