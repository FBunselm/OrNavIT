package com.ornavit.app;

import com.ornavit.logic.sql.SqlExecutionService;
import com.ornavit.logic.sql.SqlExecutionServiceImpl;
import com.ornavit.persistence.jdbc.JdbcConnectionFactory;
import com.ornavit.persistence.jdbc.JdbcSqlRepository;

public final class ApplicationContext {
    private final SqlExecutionService sqlExecutionService;

    public ApplicationContext() {
        JdbcConnectionFactory connectionFactory = new JdbcConnectionFactory();
        JdbcSqlRepository sqlRepository = new JdbcSqlRepository(connectionFactory);
        sqlExecutionService = new SqlExecutionServiceImpl(sqlRepository);
    }

    public SqlExecutionService sqlExecutionService() {
        return sqlExecutionService;
    }
}
