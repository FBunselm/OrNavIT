package com.ornavit.domain.sql;

import java.util.List;
import java.util.Objects;

public record QueryResult(List<String> columnNames, List<List<Object>> rows) {
    public QueryResult {
        Objects.requireNonNull(columnNames, "columnNames");
        Objects.requireNonNull(rows, "rows");
        columnNames = List.copyOf(columnNames);
        rows = rows.stream().map(List::copyOf).toList();
    }
}
