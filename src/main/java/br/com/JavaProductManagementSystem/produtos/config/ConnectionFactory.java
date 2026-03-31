package br.com.JavaProductManagementSystem.produtos.config;

import br.com.JavaProductManagementSystem.produtos.exception.DatabaseConnectionException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL = EnvConfig.get("DB_URL");
    private static final String USER = EnvConfig.get("DB_USER");
    private static final String PASSWORD = EnvConfig.get("DB_PASSWORD");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver JDBC não encontrado", e);
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            throw new DatabaseConnectionException("Erro ao conectar com o banco", e);
        }
    }
}