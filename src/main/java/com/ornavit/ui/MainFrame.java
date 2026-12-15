package com.ornavit.ui;

import com.ornavit.app.ApplicationContext;
import com.ornavit.ui.component.ObjectTree;
import com.ornavit.ui.component.ResultTable;
import com.ornavit.ui.component.SqlEditorPane;
import com.ornavit.ui.component.StatusBar;
import com.ornavit.ui.controller.SqlEditorController;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSplitPane;

public final class MainFrame extends JFrame {
    public MainFrame(ApplicationContext applicationContext) {
        super("OrNavIT");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(960, 640));
        setLayout(new BorderLayout());

        ObjectTree objectTree = new ObjectTree();
        SqlEditorPane sqlEditorPane = new SqlEditorPane();
        ResultTable resultTable = new ResultTable();
        StatusBar statusBar = new StatusBar();
        SqlEditorController controller =
                new SqlEditorController(applicationContext.sqlExecutionService(), sqlEditorPane, resultTable, statusBar);

        sqlEditorPane.setExecuteAction(controller::execute);
        add(createWorkspace(objectTree, sqlEditorPane, resultTable), BorderLayout.CENTER);
        add(statusBar, BorderLayout.SOUTH);
        setLocationByPlatform(true);
    }

    private static JSplitPane createWorkspace(
            ObjectTree objectTree,
            SqlEditorPane sqlEditorPane,
            ResultTable resultTable) {
        JPanel editorAndResults = new JPanel(new BorderLayout());
        editorAndResults.add(sqlEditorPane, BorderLayout.CENTER);
        editorAndResults.add(resultTable, BorderLayout.SOUTH);

        JSplitPane workspace = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, objectTree, editorAndResults);
        workspace.setDividerLocation(240);
        workspace.setResizeWeight(0.25);
        return workspace;
    }
}
