package com.ornavit.ui.controller;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.sql.QueryResult;
import com.ornavit.logic.sql.SqlExecutionService;
import com.ornavit.ui.component.ConnectionDialog;
import com.ornavit.ui.component.ResultTable;
import com.ornavit.ui.component.SqlEditorTab;
import com.ornavit.ui.component.StatusBar;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

public final class SqlEditorController {
    private final SqlExecutionService sqlExecutionService;
    private final SqlEditorTab sqlEditorTab;
    private final ResultTable resultTable;
    private final StatusBar statusBar;
    private ConnectionProfile connectionProfile;

    public SqlEditorController(
            SqlExecutionService sqlExecutionService,
            SqlEditorTab sqlEditorTab,
            ResultTable resultTable,
            StatusBar statusBar) {
        this.sqlExecutionService = Objects.requireNonNull(sqlExecutionService, "sqlExecutionService");
        this.sqlEditorTab = Objects.requireNonNull(sqlEditorTab, "sqlEditorTab");
        this.resultTable = Objects.requireNonNull(resultTable, "resultTable");
        this.statusBar = Objects.requireNonNull(statusBar, "statusBar");
    }

    public void execute() {
        String sql = sqlEditorTab.getTextPane().getText();
        if (sql.trim().isEmpty()) {
            statusBar.showMessage("Enter a SQL statement.");
            return;
        }
        if (connectionProfile == null) {
            connectionProfile = ConnectionDialog.showDialog(sqlEditorTab);
            if (connectionProfile == null) {
                statusBar.showMessage("No connection configured.");
                return;
            }
        }

        statusBar.showMessage("Executing...");
        new SwingWorker<QueryResult, Void>() {
            @Override
            protected QueryResult doInBackground() {
                return sqlExecutionService.execute(connectionProfile, sql);
            }

            @Override
            protected void done() {
                try {
                    resultTable.showResult(get());
                    statusBar.showMessage("Execution completed.");
                } catch (Exception exception) {
                    showError(exception);
                }
            }
        }.execute();
    }

    private void showError(Exception exception) {
        SwingUtilities.invokeLater(() -> {
            statusBar.showMessage("Execution failed.");
            JOptionPane.showMessageDialog(
                    sqlEditorTab,
                    exception.getCause() == null ? exception.getMessage() : exception.getCause().getMessage(),
                    "SQL execution failed",
                    JOptionPane.ERROR_MESSAGE);
        });
    }
}
