package com.ornavit.ui.component;

import com.ornavit.domain.sql.QueryResult;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public final class ResultTable extends JScrollPane {
    private final DefaultTableModel tableModel;

    public ResultTable() {
        tableModel = new DefaultTableModel();
        JTable table = new JTable(tableModel);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        setViewportView(table);
        setBorder(BorderFactory.createTitledBorder("Results"));
        setPreferredSize(new java.awt.Dimension(600, 220));
    }

    public void showResult(QueryResult result) {
        tableModel.setDataVector(
                result.rows().stream().map(row -> row.toArray()).toArray(Object[][]::new),
                result.columnNames().toArray());
    }
}
