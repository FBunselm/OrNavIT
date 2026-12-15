package com.ornavit.persistence.jdbc;

import com.ornavit.domain.sql.QueryResult;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class JdbcResultSetMapper {
    public QueryResult map(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metadata = resultSet.getMetaData();
        int columnCount = metadata.getColumnCount();
        List<String> columnNames = new ArrayList<>(columnCount);

        for (int column = 1; column <= columnCount; column++) {
            columnNames.add(metadata.getColumnLabel(column));
        }

        List<List<Object>> rows = new ArrayList<>();
        while (resultSet.next()) {
            List<Object> row = new ArrayList<>(columnCount);
            for (int column = 1; column <= columnCount; column++) {
                row.add(resultSet.getObject(column));
            }
            rows.add(row);
        }
        return new QueryResult(columnNames, rows);
    }
}
