    
package util;

import model.Conexao;
import model.Aeronave;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AeronaveDAO {

    public void salvar(Aeronave aeronave) {
        String sql = "INSERT INTO aeronaves (modelo, identificacao, capacidade) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aeronave.getModelo());
            stmt.setString(2, aeronave.getIdentificacao());
            stmt.setInt(3, aeronave.getCapacidade());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar aeronave: " + e.getMessage(), e);
        }
    }

    public List<Aeronave> listar() {
        List<Aeronave> aeronaves = new ArrayList<>();
        String sql = "SELECT * FROM aeronaves";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Aeronave aeronave = new Aeronave(
                        rs.getString("modelo"),
                        rs.getString("identificacao"),
                        rs.getInt("capacidade")
                );
                aeronaves.add(aeronave);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar aeronaves: " + e.getMessage(), e);
        }
        return aeronaves;
    }

    public void excluir(String identificacao) {
        String sql = "DELETE FROM aeronaves WHERE identificacao = ?";
        
        try (Connection con = Conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
             
            stmt.setString(1, identificacao);
            int afetadas = stmt.executeUpdate();
            
            if (afetadas == 0) {
                throw new RuntimeException("Aeronave não encontrada.");
            }
        }
        catch (SQLIntegrityConstraintViolationException fkEx) {
            throw new RuntimeException(
                "Não é possível excluir a aeronave “" + identificacao +
                "” pois existem viagens já cadastradas com ela."
            );
        }
        catch (SQLException ex) {
            throw new RuntimeException("Erro ao excluir aeronave: " + ex.getMessage(), ex);
        }
    }
}