package com.ornavit.ui.component;

import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

public final class ObjectTree extends JScrollPane {
    public ObjectTree() {
        super(new JTree(createRoot()));
        setBorder(javax.swing.BorderFactory.createTitledBorder("Database objects"));
    }

    private static DefaultMutableTreeNode createRoot() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("Connections");
        root.add(new DefaultMutableTreeNode("No connection"));
        return root;
    }
}
