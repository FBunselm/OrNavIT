package com.ornavit.logic.sql;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.sql.QueryResult;
import com.ornavit.domain.sql.SqlStatement;
import com.ornavit.logic.port.SqlRepository;
import java.util.Objects;

public final class SqlExecutionServiceImpl implements SqlExecutionService {
    private final SqlRepository sqlRepository;

    public SqlExecutionServiceImpl(SqlRepository sqlRepository) {
        this.sqlRepository = Objects.requireNonNull(sqlRepository, "sqlRepository");
    }

    @Override
    public QueryResult execute(ConnectionProfile profile, String sql) {
        Objects.requireNonNull(profile, "profile");
        Objects.requireNonNull(sql, "sql");

        if (sql.trim().isEmpty()) {
            throw new IllegalArgumentException("sql must not be blank");
        }
        return sqlRepository.execute(profile, new SqlStatement(sql));
    }
}
