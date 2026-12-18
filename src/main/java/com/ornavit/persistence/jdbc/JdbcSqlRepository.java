package com.ornavit.persistence.jdbc;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.exception.OrNavItException;
import com.ornavit.domain.sql.QueryResult;
import com.ornavit.domain.sql.SqlStatement;
import com.ornavit.logic.port.ConnectionRepository;
import com.ornavit.logic.port.SqlRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class JdbcSqlRepository implements SqlRepository {
    private final ConnectionRepository connectionRepository;
    private final JdbcResultSetMapper resultSetMapper;

    public JdbcSqlRepository(ConnectionRepository connectionRepository) {
        this.connectionRepository = Objects.requireNonNull(connectionRepository, "connectionRepository");
        resultSetMapper = new JdbcResultSetMapper();
    }

    @Override
    public QueryResult execute(ConnectionProfile profile, SqlStatement statement) {
        Objects.requireNonNull(profile, "profile");
        Objects.requireNonNull(statement, "statement");

        try (Connection connection = connectionRepository.open(profile);
                PreparedStatement preparedStatement = connection.prepareStatement(statement.sql())) {
            bindParameters(preparedStatement, statement);

            if (preparedStatement.execute()) {
                try (ResultSet resultSet = preparedStatement.getResultSet()) {
                    return resultSetMapper.map(resultSet);
                }
            }
            return new QueryResult(Collections.emptyList(), Collections.emptyList());
        } catch (SQLException exception) {
            throw new OrNavItException("The SQL statement could not be executed.", exception);
        }
    }

    private static void bindParameters(PreparedStatement statement, SqlStatement sqlStatement)
            throws SQLException {
        for (int index = 0; index < sqlStatement.parameters().size(); index++) {
            statement.setObject(index + 1, sqlStatement.parameters().get(index));
        }
    }
}
