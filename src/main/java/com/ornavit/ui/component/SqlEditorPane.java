package com.ornavit.ui.component;

import java.awt.BorderLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public final class SqlEditorPane extends JPanel {
    private final JTextArea editor;
    private final JButton executeButton;

    public SqlEditorPane() {
        super(new BorderLayout());
        editor = new JTextArea();
        editor.setTabSize(4);
        editor.setLineWrap(false);

        executeButton = new JButton("Execute");
        executeButton.setMnemonic(KeyEvent.VK_E);

        JPanel toolbar = new JPanel();
        toolbar.add(executeButton);

        add(toolbar, BorderLayout.NORTH);
        add(new JScrollPane(editor), BorderLayout.CENTER);
        setBorder(BorderFactory.createTitledBorder("SQL Editor"));

        editor.getInputMap().put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, InputEvent.CTRL_DOWN_MASK),
                "execute");
        editor.getActionMap().put("execute", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                executeButton.doClick();
            }
        });
    }

    public void setExecuteAction(Runnable action) {
        executeButton.addActionListener(event -> action.run());
    }

    public String sqlText() {
        return editor.getText();
    }
}
