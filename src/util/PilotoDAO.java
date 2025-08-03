
package util;

import model.Conexao;
import model.Piloto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PilotoDAO {

    public void salvar(Piloto piloto) {
        String sql = "INSERT INTO pilotos (nome, cpf, licenca) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, piloto.getNome());
            stmt.setString(2, piloto.getCpf());
            stmt.setString(3, piloto.getLicenca());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar piloto: " + e.getMessage(), e);
        }
    }

    public List<Piloto> listar() {
        List<Piloto> pilotos = new ArrayList<>();
        String sql = "SELECT * FROM pilotos";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Piloto piloto = new Piloto(
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("licenca")
                );
                pilotos.add(piloto);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pilotos: " + e.getMessage(), e);
        }
        return pilotos;
    }

    public boolean hasViagensVinculadas(String cpf) {
        String sql = """
            SELECT COUNT(*) 
              FROM viagens v
              JOIN pilotos p 
                ON v.piloto_id = p.id
             WHERE p.cpf = ?
            """;
        try (Connection con = Conexao.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cpf);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(
                "Erro ao verificar viagens vinculadas ao piloto: " + e.getMessage(), e
            );
        }
    }
    
    
    
    
 
    public void excluir(String cpf) {
        // 1) Bloqueia já no DAO se houver viagens atreladas
        if (hasViagensVinculadas(cpf)) {
            throw new RuntimeException(
                "Não é possível excluir esse piloto, pois ele está cadastrado em uma viagem."
            );
        }

        String sql = "DELETE FROM pilotos WHERE cpf = ?";
        try (Connection con = Conexao.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cpf);
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new RuntimeException("Piloto não encontrado.");
            }
        }
        catch (SQLIntegrityConstraintViolationException fkEx) {
            // Mensagem clara para Foreign Key
            throw new RuntimeException(
                "Não é possível excluir esse piloto, pois ele está cadastrado em uma viagem."
            );
        }
        catch (SQLException ex) {
            throw new RuntimeException(
                "Erro ao excluir piloto: " + ex.getMessage(), ex
            );
        }
    }
    }
