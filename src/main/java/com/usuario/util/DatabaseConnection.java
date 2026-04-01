package com.usuario.util;

import java.sql.*;

public class DatabaseConnection {

    private static String URL = "jdbc:mysql://localhost:3306/usuarios";
    private static String USER = "usuarios";
    private static String PASSWORD = "usuarios";

    public static void setConfig(String url, String user, String password) {
        URL = url;
        USER = user;
        PASSWORD = password;
        conexao = null;
    }

    private static Connection conexao;

    public static Connection getConnection() {
        if (conexao == null) {
            try {
                conexao = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao conectar ao banco de dados", e);
            }
        }
        return conexao;
    }
    public static void closeConnection() {
        if (conexao != null) {
            try {
                conexao.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}