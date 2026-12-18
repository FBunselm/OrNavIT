package com.ornavit.domain.sql;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class QueryResult {
    private final List<String> columnNames;
    private final List<List<Object>> rows;

    public QueryResult(List<String> columnNames, List<List<Object>> rows) {
        Objects.requireNonNull(columnNames, "columnNames");
        Objects.requireNonNull(rows, "rows");
        this.columnNames = java.util.Collections.unmodifiableList(new java.util.ArrayList<>(columnNames));
        this.rows = rows.stream()
                .map(row -> java.util.Collections.unmodifiableList(new java.util.ArrayList<>(row)))
                .collect(Collectors.collectingAndThen(
                        Collectors.toList(),
                        java.util.Collections::unmodifiableList));
    }

    public List<String> columnNames() {
        return columnNames;
    }

    public List<List<Object>> rows() {
        return rows;
    }
}
