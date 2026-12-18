package com.ornavit.ui.component;

import com.ornavit.ui.syntax.LanguageDefinitionLoader;
import com.ornavit.ui.syntax.SyntaxHighlightController;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;

public final class SqlEditorTab extends JScrollPane {
    private final JTextPane textPane;
    private final SyntaxHighlightController syntaxHighlightController;

    public SqlEditorTab(String content) {
        textPane = new JTextPane();
        textPane.setText(content);
        textPane.setFont(new Font("Courier New", Font.PLAIN, 18));
        syntaxHighlightController = new SyntaxHighlightController(
                textPane,
                LanguageDefinitionLoader.load("sql"));

        setViewportView(textPane);
        setRowHeaderView(new LineNumberView(textPane));
        getRowHeader().setOpaque(true);
        getRowHeader().setBackground(Color.LIGHT_GRAY);
        textPane.setCaretPosition(0);
    }

    public JTextPane getTextPane() {
        return textPane;
    }

    public void dispose() {
        syntaxHighlightController.close();
    }
}
