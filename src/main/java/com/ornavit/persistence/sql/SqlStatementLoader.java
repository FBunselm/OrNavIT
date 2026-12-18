package com.ornavit.persistence.sql;

import com.ornavit.domain.exception.OrNavItException;
import com.ornavit.persistence.dialect.DatabaseDialect;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public final class SqlStatementLoader {
    public String load(DatabaseDialect dialect, String statementName) {
        Objects.requireNonNull(dialect, "dialect");
        Objects.requireNonNull(statementName, "statementName");

        String resourceName = "/" + dialect.resourceDirectory() + "/" + statementName + ".sql";
        try (InputStream inputStream = SqlStatementLoader.class.getResourceAsStream(resourceName)) {
            if (inputStream == null) {
                throw new OrNavItException("SQL resource not found: " + resourceName);
            }
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
            return new String(output.toByteArray(), StandardCharsets.UTF_8).trim();
        } catch (IOException exception) {
            throw new OrNavItException("SQL resource could not be loaded: " + resourceName, exception);
        }
    }
}
