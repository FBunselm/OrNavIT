package com.ornavit.domain.sql;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class SqlStatement {
    private final String sql;
    private final List<Object> parameters;

    public SqlStatement(String sql, List<Object> parameters) {
        Objects.requireNonNull(sql, "sql");
        Objects.requireNonNull(parameters, "parameters");

        if (sql.trim().isEmpty()) {
            throw new IllegalArgumentException("sql must not be blank");
        }
        this.sql = sql;
        this.parameters = Collections.unmodifiableList(new java.util.ArrayList<>(parameters));
    }

    public SqlStatement(String sql) {
        this(sql, Collections.emptyList());
    }

    public String sql() {
        return sql;
    }

    public List<Object> parameters() {
        return parameters;
    }
}
