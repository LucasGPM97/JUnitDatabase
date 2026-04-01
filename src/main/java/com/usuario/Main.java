package com.usuario;

import com.usuario.dao.UsuarioDAO;
import com.usuario.model.Usuario;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Usuario user = new Usuario("Lucas", "lucas@email.com");
        UsuarioDAO dao = new UsuarioDAO();

        try {
            dao.salvar(user);
            System.out.println("Usuário salvo com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao salvar usuário: " + e.getMessage());
        }
    }
}
