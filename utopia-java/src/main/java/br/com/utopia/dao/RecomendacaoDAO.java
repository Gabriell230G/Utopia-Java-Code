package br.com.utopia.dao;

import br.com.utopia.model.Recomendacao;
import br.com.utopia.model.Recomendacao.Prioridade;
import br.com.utopia.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// 🗄️ UTOPIA — RecomendacaoDAO
// 📦 Operações CRUD para Recomendações de Intervenção
// 🎓 Conceitos: DAO Pattern, PreparedStatement, Enum no banco
// ============================================================

public class RecomendacaoDAO {

    // ============================================================
    // ➕ INSERT — Salvar recomendação
    // ============================================================
    public boolean inserir(Recomendacao r) {
        String sql = """
            INSERT INTO TB_RECOMENDACAO
              (ID, MUNICIPIO_ID, TIPO, DESCRICAO, PRIORIDADE,
               CUSTO_ESTIMADO, PRAZO_ESTIMADO, IMPACTO_SCORE)
            VALUES (SEQ_RECOMENDACAO.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1,    r.getMunicipioId());
            ps.setString(2, r.getTipo());
            ps.setString(3, r.getDescricao());
            ps.setString(4, r.getPrioridade().name()); // 🔢 Enum → String
            ps.setString(5, r.getCustoEstimado());
            ps.setString(6, r.getPrazoEstimado());
            ps.setDouble(7, r.getImpactoScore());

            int linhas = ps.executeUpdate();
            System.out.println("✅ Recomendação inserida: " + r.getTipo());
            return linhas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir recomendação: " + e.getMessage());
            return false;
        }
    }

    // ============================================================
    // 🔍 SELECT — Listar recomendações por município
    // ============================================================
    public List<Recomendacao> buscarPorMunicipio(int municipioId) {
        List<Recomendacao> lista = new ArrayList<>();
        String sql = """
            SELECT * FROM TB_RECOMENDACAO
            WHERE MUNICIPIO_ID = ?
            ORDER BY
              CASE PRIORIDADE
                WHEN 'CRITICA'     THEN 1
                WHEN 'URGENTE'     THEN 2
                WHEN 'ESTRATEGICA' THEN 3
              END
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, municipioId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapearResultSet(rs));
            }
            System.out.println("📋 Recomendações para município " + municipioId + ": " + lista.size());

        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar recomendações: " + e.getMessage());
        }
        return lista;
    }

    // ============================================================
    // 🔧 HELPER — Mapear ResultSet → Recomendacao
    // ============================================================
    private Recomendacao mapearResultSet(ResultSet rs) throws SQLException {
        return new Recomendacao(
            rs.getInt("ID"),
            rs.getInt("MUNICIPIO_ID"),
            rs.getString("TIPO"),
            rs.getString("DESCRICAO"),
            Prioridade.valueOf(rs.getString("PRIORIDADE")), // 🔢 String → Enum
            rs.getString("CUSTO_ESTIMADO"),
            rs.getString("PRAZO_ESTIMADO"),
            rs.getDouble("IMPACTO_SCORE")
        );
    }
}
