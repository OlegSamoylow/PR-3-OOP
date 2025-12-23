package com.mobilebanking;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;         
import com.google.inject.name.Names;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MobileBankingModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(String.class)
                .annotatedWith(Names.named("JDBC URL"))
                .toInstance("jdbc:sqlite:target/mobilebanking.db");
    }

    @Provides
    @Singleton
    Connection provideConnection(@Named("JDBC URL") String url) {
        try {
            Connection conn = DriverManager.getConnection(url);
            createTable(conn);
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException("Не вдалося підключитися до БД", e);
        }
    }

    private void createTable(Connection conn) throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS transactions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    amount REAL NOT NULL,
                    description TEXT NOT NULL,
                    disputed INTEGER NOT NULL
                )""";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }
}