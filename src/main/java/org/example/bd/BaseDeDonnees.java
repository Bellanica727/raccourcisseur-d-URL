package org.example.bd;


import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class BaseDeDonnees {

    private final HikariDataSource dataSource;

    public BaseDeDonnees() {
        this("jdbc:h2:file:./data/liens");
    }

    public BaseDeDonnees(String url) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername("sa");
        config.setPassword("");

        config.setMaximumPoolSize(10);
        config.setMinimumIdle(1);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        config.setPoolName("PoolH2");

        dataSource = new HikariDataSource(config);
        creerTable();
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public void fermer() {
        dataSource.close();
    }

    // Création table
    private void creerTable() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("""
             CREATE TABLE IF NOT EXISTS liens (
                 id BIGINT AUTO_INCREMENT PRIMARY KEY, 
                 code VARCHAR(10) NOT NULL UNIQUE, 
                 url_originale VARCHAR(2048) NOT NULL, 
                 nb_clics INTEGER NOT NULL DEFAULT 0, 
                 date_creation TIMESTAMP NOT NULL
             );
             """);
            // Attraper un erreur si la création de table est impossible de le créer
        } catch (SQLException e) {
            throw new RuntimeException("La création de la table est impossible", e);
        }
    }
}
