package br.com.brightspot.soap.repository;

import br.com.brightspot.soap.config.DatabaseConnection;
import br.com.brightspot.soap.model.Alerta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AlertaRepository {

    public List<Alerta> buscarAlertasPorGadget(Long gadgetId) {
        List<Alerta> historico = new ArrayList<>();

        String sql = "SELECT id, gadget_id, nivel_risco, mensagem_ia, acao_sugerida, data_alerta " +
                "FROM bs_alertas " +
                "WHERE gadget_id = ? " +
                "ORDER BY data_alerta DESC";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, gadgetId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Long id = rs.getLong("id");
                    Long dbGadgetId = rs.getLong("gadget_id");
                    String nivelRisco = rs.getString("nivel_risco");
                    String mensagemIa = rs.getString("mensagem_ia");
                    String acaoSugerida = rs.getString("acao_sugerida");

                    Timestamp dataTimestamp = rs.getTimestamp("data_alerta");
                    String dataAlerta = (dataTimestamp != null) ? dataTimestamp.toLocalDateTime().toString() : "";

                    historico.add(new Alerta(id, dbGadgetId, nivelRisco, mensagemIa, acaoSugerida, dataAlerta));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar alertas no Oracle DB: " + e.getMessage());
            historico.add(new Alerta(null, gadgetId, "ERRO", "Falha de comunicação com o banco", null, ""));
        }

        return historico;
    }
}