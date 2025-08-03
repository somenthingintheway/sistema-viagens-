package util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Aeronave;
import model.Conexao;
import model.Piloto;
import model.Voo;

public class ViagemDAO {

    public List<Aeronave> buscarAeronaves() {
        List<Aeronave> aeronaves = new ArrayList<>();
        String sql = "SELECT * FROM aeronaves";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                aeronaves.add(new Aeronave(
                        rs.getInt("id"),
                        rs.getString("modelo"),
                        rs.getString("identificacao"),
                        rs.getInt("capacidade")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return aeronaves;
    }

    public List<Piloto> buscarPilotos() {
        List<Piloto> pilotos = new ArrayList<>();
        String sql = "SELECT * FROM pilotos";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                pilotos.add(new Piloto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("licenca")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pilotos;
    }

    public void salvarViagem(Voo viagem) {
        String sql = "INSERT INTO viagens (aeronave_id, piloto_id, cliente_nome, origem, destino, data_hora, valor) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, viagem.getAeronave().getId());
            stmt.setInt(2, viagem.getPiloto().getId());
            stmt.setString(3, viagem.getClienteNome());
            stmt.setString(4, viagem.getOrigem());
            stmt.setString(5, viagem.getDestino());
            stmt.setTimestamp(6, Timestamp.valueOf(viagem.getDataHora()));
            stmt.setString(7, viagem.getValor());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Voo> buscarViagens() {
        List<Voo> viagens = new ArrayList<>();
        String sql = "SELECT v.id, v.origem, v.destino, v.cliente_nome, v.data_hora, v.valor, " +
                     "a.id AS aeronave_id, a.modelo, a.identificacao, a.capacidade, " +
                     "p.id AS piloto_id, p.nome, p.cpf, p.licenca " +
                     "FROM viagens v " +
                     "JOIN aeronaves a ON v.aeronave_id = a.id " +
                     "JOIN pilotos p ON v.piloto_id = p.id";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Aeronave aeronave = new Aeronave(
                        rs.getInt("aeronave_id"),
                        rs.getString("modelo"),
                        rs.getString("identificacao"),
                        rs.getInt("capacidade")
                );

                Piloto piloto = new Piloto(
                        rs.getInt("piloto_id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("licenca")
                );

                Voo viagem = new Voo(
                        aeronave,
                        piloto,
                        rs.getString("destino"),
                        rs.getString("origem"),
                        rs.getTimestamp("data_hora").toLocalDateTime(),
                        rs.getString("valor"),
                        rs.getString("cliente_nome")
                );

                viagens.add(viagem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return viagens;
    }
    
    }