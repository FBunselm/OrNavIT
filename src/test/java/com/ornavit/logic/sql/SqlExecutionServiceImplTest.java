package com.ornavit.logic.sql;

import static org.junit.jupiter.api.Assertions.assertThrows;

import com.ornavit.domain.connection.ConnectionProfile;
import org.junit.jupiter.api.Test;

class SqlExecutionServiceImplTest {
    private final SqlExecutionService service =
            new SqlExecutionServiceImpl((profile, statement) -> null);
    private final ConnectionProfile profile =
            new ConnectionProfile("test", "jdbc:test", "user", "password", "example.TestDriver");

    @Test
    void rejectsBlankSql() {
        assertThrows(IllegalArgumentException.class, () -> service.execute(profile, " "));
    }
}
