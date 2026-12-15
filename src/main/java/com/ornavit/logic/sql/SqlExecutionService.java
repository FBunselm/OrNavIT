package com.ornavit.logic.sql;

import com.ornavit.domain.connection.ConnectionProfile;
import com.ornavit.domain.sql.QueryResult;

public interface SqlExecutionService {
    QueryResult execute(ConnectionProfile profile, String sql);
}
