package com.ornavit.logic.port;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.sql.QueryResult;
import com.ornavit.domain.sql.SqlStatement;

public interface SqlRepository {
    QueryResult execute(ConnectionProfile profile, SqlStatement statement);
}
