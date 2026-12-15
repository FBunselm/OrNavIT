package com.ornavit.ui.controller;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.sql.QueryResult;
import com.ornavit.logic.sql.SqlExecutionService;
import com.ornavit.ui.component.ConnectionDialog;
import com.ornavit.ui.component.ResultTable;
import com.ornavit.ui.component.SqlEditorPane;
import com.ornavit.ui.component.StatusBar;
import java.util.Objects;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

public final class SqlEditorController {
    private final SqlExecutionService sqlExecutionService;
    private final SqlEditorPane sqlEditorPane;
    private final ResultTable resultTable;
    private final StatusBar statusBar;
    private ConnectionProfile connectionProfile;

    public SqlEditorController(
            SqlExecutionService sqlExecutionService,
            SqlEditorPane sqlEditorPane,
            ResultTable resultTable,
            StatusBar statusBar) {
        this.sqlExecutionService = Objects.requireNonNull(sqlExecutionService, "sqlExecutionService");
        this.sqlEditorPane = Objects.requireNonNull(sqlEditorPane, "sqlEditorPane");
        this.resultTable = Objects.requireNonNull(resultTable, "resultTable");
        this.statusBar = Objects.requireNonNull(statusBar, "statusBar");
    }

    public void execute() {
        String sql = sqlEditorPane.sqlText();
        if (sql.isBlank()) {
            statusBar.showMessage("Enter a SQL statement.");
            return;
        }
        if (connectionProfile == null) {
            connectionProfile = ConnectionDialog.showDialog(sqlEditorPane);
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
                    sqlEditorPane,
                    exception.getCause() == null ? exception.getMessage() : exception.getCause().getMessage(),
                    "SQL execution failed",
                    JOptionPane.ERROR_MESSAGE);
        });
    }
}
