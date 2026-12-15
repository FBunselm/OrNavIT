package com.ornavit.persistence.jdbc;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.exception.OrNavItException;
import com.ornavit.logic.port.ConnectionRepository;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Objects;

public final class JdbcConnectionFactory implements ConnectionRepository {
    @Override
    public Connection open(ConnectionProfile profile) {
        Objects.requireNonNull(profile, "profile");

        try {
            Class.forName(profile.driverClassName());
            return DriverManager.getConnection(profile.jdbcUrl(), profile.user(), profile.password());
        } catch (ClassNotFoundException | SQLException exception) {
            throw new OrNavItException(
                    "The database connection could not be opened for " + profile.name() + ".",
                    exception);
        }
    }
}
