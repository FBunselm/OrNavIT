package com.ornavit.persistence.sql;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ornavit.domain.exception.OrNavItException;
import com.ornavit.persistence.dialect.GenericJdbcDialect;
import org.junit.jupiter.api.Test;

class SqlStatementLoaderTest {
    private final SqlStatementLoader loader = new SqlStatementLoader();

    @Test
    void loadsConfiguredStatement() {
        String statement = loader.load(new GenericJdbcDialect(), "schema");

        assertFalse(statement.trim().isEmpty());
    }

    @Test
    void rejectsMissingStatement() {
        assertThrows(
                OrNavItException.class,
                () -> loader.load(new GenericJdbcDialect(), "missing"));
    }
}
