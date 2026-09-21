package dao;

import database.conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class UsuarioDAO {

    public UsuarioDAO() {
    }

    public boolean login(int matricula, String senha) {

        String sql = """
            SELECT senha, primeiro_acesso
            FROM usuarios
            WHERE matricula = ?
        """;

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            ResultSet resultado = stmt.executeQuery();

            if (!resultado.next()) {
                return false;
            }

            String senhaBanco = resultado.getString("senha");
            boolean primeiroAcesso = resultado.getBoolean("primeiro_acesso");

            // Primeiro acesso: qualquer senha informada será aceita
            if (primeiroAcesso) {

                String sqlAtualizar = """
                    UPDATE usuarios
                    SET senha = ?, primeiro_acesso = FALSE
                    WHERE matricula = ?
                """;

                try (PreparedStatement atualizar =
                        conexaoBD.prepareStatement(sqlAtualizar)) {

                    atualizar.setString(1, senha);
                    atualizar.setInt(2, matricula);
                    atualizar.executeUpdate();
                }

                return true;
            }

            // A partir do segundo acesso, verifica a senha salva
            return senhaBanco.equals(senha);

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro no login: " + e.getMessage()
            );

            return false;
        }
    }

    public String buscarCargo(int matricula) {

        String sql = "SELECT cargo FROM usuarios WHERE matricula = ?";

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            ResultSet resultado = stmt.executeQuery();

            if (resultado.next()) {
                return resultado.getString("cargo");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        return null;
    }
    public void cadastrar(String nome, int matricula, String cargo) {

        String sql = """
            INSERT INTO usuarios
            (matricula, nome, cargo, senha, primeiro_acesso)
            VALUES (?, ?, ?, '', TRUE)
        """;

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setInt(1, matricula);
            stmt.setString(2, nome);
            stmt.setString(3, cargo);

            stmt.executeUpdate();

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao cadastrar usuário: " + e.getMessage()
            );
        }
    }
    public void listar(DefaultTableModel modelo) {

        modelo.setRowCount(0);

        String sql = """
            SELECT nome, matricula, cargo
            FROM usuarios
            ORDER BY nome
        """;

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                modelo.addRow(new Object[]{
                    resultado.getString("nome"),
                    resultado.getInt("matricula"),
                    resultado.getString("cargo")
                });
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao buscar usuários: " + e.getMessage()
            );
        }
    }
    public void excluir(int matricula) {

        String sqlVeiculos = """
            UPDATE veiculos
            SET responsavel = NULL
            WHERE responsavel = ?
        """;

        String sqlUsuario = """
            DELETE FROM usuarios
            WHERE matricula = ?
        """;

        try (Connection conexaoBD = conexao.conectar()) {

            try (PreparedStatement stmtVeiculos =
                    conexaoBD.prepareStatement(sqlVeiculos)) {

                stmtVeiculos.setInt(1, matricula);
                stmtVeiculos.executeUpdate();
            }

            try (PreparedStatement stmtUsuario =
                    conexaoBD.prepareStatement(sqlUsuario)) {

                stmtUsuario.setInt(1, matricula);
                stmtUsuario.executeUpdate();
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao excluir usuário: " + e.getMessage()
            );
        }
    }
}