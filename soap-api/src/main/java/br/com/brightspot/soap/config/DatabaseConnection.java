package br.com.brightspot.soap.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASS = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (URL == null || USER == null || PASS == null) {
            throw new IllegalStateException(
                    "Variáveis de ambiente do banco de dados não encontradas! (DB_URL, DB_USER, DB_PASSWORD)");
        }

        return DriverManager.getConnection(URL, USER, PASS);
    }
}