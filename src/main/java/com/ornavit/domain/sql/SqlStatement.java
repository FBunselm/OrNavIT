package com.ornavit.domain.sql;

import java.util.List;
import java.util.Objects;

public record SqlStatement(String sql, List<Object> parameters) {
    public SqlStatement {
        Objects.requireNonNull(sql, "sql");
        Objects.requireNonNull(parameters, "parameters");

        if (sql.isBlank()) {
            throw new IllegalArgumentException("sql must not be blank");
        }
        parameters = List.copyOf(parameters);
    }

    public SqlStatement(String sql) {
        this(sql, List.of());
    }
}
