package dao;

import database.conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class VeiculoDAO {

    public void listar(DefaultTableModel modelo) {

        modelo.setRowCount(0);

        String sql = """
            SELECT v.placa, v.doca, u.nome AS responsavel
            FROM veiculos v
            LEFT JOIN usuarios u
            ON v.responsavel = u.matricula
        """;

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                String responsavel = resultado.getString("responsavel");

                if (responsavel == null) {
                    responsavel = "Não definido";
                }

                modelo.addRow(new Object[]{
                    resultado.getString("placa"),
                    resultado.getString("doca"),
                    responsavel
                });
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao buscar veículos: " + e.getMessage()
            );
        }
    }

    public void cadastrar(String placa, String doca) {

        String sql = """
            INSERT INTO veiculos (placa, doca)
            VALUES (?, ?)
        """;

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setString(1, placa);
            stmt.setString(2, doca);

            stmt.executeUpdate();

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao cadastrar veículo: " + e.getMessage()
            );
        }
    }

    public void excluir(String placa) {

        String sql = "DELETE FROM veiculos WHERE placa = ?";

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setString(1, placa);
            stmt.executeUpdate();

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao excluir veículo: " + e.getMessage()
            );
        }
    }

    public boolean responsabilizar(String placa, int matricula) {

        String sqlVerificar = """
            SELECT COUNT(*)
            FROM veiculos
            WHERE responsavel = ?
        """;

        String sqlResponsabilizar = """
            UPDATE veiculos
            SET responsavel = ?
            WHERE placa = ?
        """;

        try (Connection conexaoBD = conexao.conectar()) {

            // Verifica se o motorista já possui um veículo
            try (PreparedStatement stmtVerificar =
                    conexaoBD.prepareStatement(sqlVerificar)) {

                stmtVerificar.setInt(1, matricula);

                ResultSet resultado = stmtVerificar.executeQuery();

                if (resultado.next() && resultado.getInt(1) > 0) {
                    return false;
                }
            }

            // Responsabiliza o motorista pelo veículo
            try (PreparedStatement stmt =
                    conexaoBD.prepareStatement(sqlResponsabilizar)) {

                stmt.setInt(1, matricula);
                stmt.setString(2, placa);

                stmt.executeUpdate();

                return true;
            }

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao responsabilizar veículo: " + e.getMessage()
            );

            return false;
        }
    }
    public boolean liberar(String placa, int matricula, boolean gerente) {

        String sql;

        if (gerente) {
            sql = """
                UPDATE veiculos
                SET responsavel = NULL
                WHERE placa = ?
            """;
        } else {
            sql = """
                UPDATE veiculos
                SET responsavel = NULL
                WHERE placa = ?
                AND responsavel = ?
            """;
        }

        try (Connection conexaoBD = conexao.conectar();
             PreparedStatement stmt = conexaoBD.prepareStatement(sql)) {

            stmt.setString(1, placa);

            if (!gerente) {
                stmt.setInt(2, matricula);
            }

            int alterados = stmt.executeUpdate();

            return alterados > 0;

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Erro ao liberar veículo: " + e.getMessage()
            );

            return false;
        }
    }
}