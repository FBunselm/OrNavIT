package com.ornavit.logic.port;

import com.ornavit.domain.connection.ConnectionProfile;
import java.sql.Connection;

public interface ConnectionRepository {
    Connection open(ConnectionProfile profile);
}
