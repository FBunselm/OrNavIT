package com.ornavit.persistence.dialect;

public final class GenericJdbcDialect implements DatabaseDialect {
    @Override
    public String name() {
        return "generic";
    }

    @Override
    public String resourceDirectory() {
        return "sql/generic";
    }
}
