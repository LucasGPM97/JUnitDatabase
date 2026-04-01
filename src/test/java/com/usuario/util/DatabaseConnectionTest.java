package com.usuario.util;

import org.junit.jupiter.api.*;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.*;

public class DatabaseConnectionTest {
    @Test
    void deveConectarComSucesso() {
        DatabaseConnection.setConfig(
                "jdbc:mysql://localhost:3306/usuarios",
                "usuarios",
                "usuarios"
        );

        Connection conexao = DatabaseConnection.getConnection();
        assertNotNull(conexao);
    }

    @Test
    void deveFalharAoConectar() {
        DatabaseConnection.setConfig(
                "jdbc:mysql://localhost:3306/usuarios",
                "errado",
                "errado"
        );

        assertThrows(RuntimeException.class, () -> {
            DatabaseConnection.getConnection();
        });
    }

    @AfterAll
    static void finalizar() {
        DatabaseConnection.closeConnection();
    }
}