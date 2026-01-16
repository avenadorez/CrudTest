package org.example.util;

import org.postgresql.ds.PGSimpleDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ConfiguredDataSource {

    private final PGSimpleDataSource pgSimpleDataSource = new PGSimpleDataSource();

    public ConfiguredDataSource() {
        pgSimpleDataSource.setURL("jdbc:postgresql://localhost:5432/postgres");
        pgSimpleDataSource.setUser("postgres");
        pgSimpleDataSource.setPassword("postgres");
    }

    // may return null
    public Connection getConnection() {
        Connection connection = null;
        try {
            connection = pgSimpleDataSource.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Could not establish connection to database");
        }
        return connection;
    }
}