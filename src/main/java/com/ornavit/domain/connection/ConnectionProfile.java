package com.ornavit.domain.connection;

import java.util.Objects;

public record ConnectionProfile(
        String name,
        String jdbcUrl,
        String user,
        String password,
        String driverClassName) {

    public ConnectionProfile {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(jdbcUrl, "jdbcUrl");
        Objects.requireNonNull(user, "user");
        Objects.requireNonNull(password, "password");
        Objects.requireNonNull(driverClassName, "driverClassName");

        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (jdbcUrl.isBlank()) {
            throw new IllegalArgumentException("jdbcUrl must not be blank");
        }
        if (driverClassName.isBlank()) {
            throw new IllegalArgumentException("driverClassName must not be blank");
        }
    }
}
