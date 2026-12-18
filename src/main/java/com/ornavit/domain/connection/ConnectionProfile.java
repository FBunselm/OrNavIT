package com.ornavit.domain.connection;

import java.util.Objects;

public final class ConnectionProfile {
    private final String name;
    private final String jdbcUrl;
    private final String user;
    private final String password;
    private final String driverClassName;

    public ConnectionProfile(
            String name,
            String jdbcUrl,
            String user,
            String password,
            String driverClassName) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(jdbcUrl, "jdbcUrl");
        Objects.requireNonNull(user, "user");
        Objects.requireNonNull(password, "password");
        Objects.requireNonNull(driverClassName, "driverClassName");

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (jdbcUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("jdbcUrl must not be blank");
        }
        if (driverClassName.trim().isEmpty()) {
            throw new IllegalArgumentException("driverClassName must not be blank");
        }

        this.name = name;
        this.jdbcUrl = jdbcUrl;
        this.user = user;
        this.password = password;
        this.driverClassName = driverClassName;
    }

    public String name() {
        return name;
    }

    public String jdbcUrl() {
        return jdbcUrl;
    }

    public String user() {
        return user;
    }

    public String password() {
        return password;
    }

    public String driverClassName() {
        return driverClassName;
    }
}
