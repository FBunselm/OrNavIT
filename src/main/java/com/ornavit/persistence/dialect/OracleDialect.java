package com.ornavit.persistence.dialect;

public final class OracleDialect implements DatabaseDialect {
    @Override
    public String name() {
        return "oracle";
    }

    @Override
    public String resourceDirectory() {
        return "sql/oracle";
    }
}
