package br.com.utopia.dao;

import br.com.utopia.model.Municipio;
import br.com.utopia.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// ============================================================
// 🗄️ UTOPIA — MunicipioDAO
// 📦 Operações CRUD no banco Oracle para Municípios
// 🎓 Conceitos: DAO Pattern, PreparedStatement, ResultSet
// ============================================================

public class MunicipioDAO {

    // ============================================================
    // ➕ INSERT — Inserir município no banco
    // ============================================================
    public boolean inserir(Municipio m) {
        String sql = """
            INSERT INTO TB_MUNICIPIO
              (ID, NOME, REGIAO, POPULACAO, IDH, AREA_KM2,
               SCORE_UTOPIA, RISCO_ENCHENTES, COBERTURA_VERDE,
               INFRAESTRUTURA, SAUDE_PUBLICA, EDUCACAO)
            VALUES (SEQ_MUNICIPIO.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // 🔗 Bind dos parâmetros
            ps.setString(1,  m.getNome());
            ps.setString(2,  m.getRegiao());
            ps.setString(3,  m.getPopulacao());
            ps.setDouble(4,  m.getIdh());
            ps.setInt(5,     m.getArea());
            ps.setInt(6,     m.getScoreUtopia());
            ps.setInt(7,     m.getRiscoEnchentes());
            ps.setInt(8,     m.getCoberturaVerde());
            ps.setInt(9,     m.getInfraestrutura());
            ps.setInt(10,    m.getSaudePublica());
            ps.setInt(11,    m.getEducacao());

            int linhas = ps.executeUpdate();
            System.out.println("✅ Município inserido: " + m.getNome() + " (" + linhas + " linha)");
            return linhas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao inserir município: " + e.getMessage());
            return false;
        }
    }

    // ============================================================
    // 🔍 SELECT ALL — Listar todos os municípios
    // ============================================================
    public List<Municipio> listarTodos() {
        List<Municipio> lista  = new ArrayList<>();
        String sql = "SELECT * FROM TB_MUNICIPIO ORDER BY SCORE_UTOPIA ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // 📋 Percorre os resultados e monta os objetos
            while (rs.next()) {
                lista.add(mapearResultSet(rs));
            }
            System.out.println("📋 Total de municípios encontrados: " + lista.size());

        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar municípios: " + e.getMessage());
        }
        return lista;
    }

    // ============================================================
    // 🔍 SELECT BY ID — Buscar município por ID
    // ============================================================
    public Municipio buscarPorId(int id) {
        String sql = "SELECT * FROM TB_MUNICIPIO WHERE ID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Municipio m = mapearResultSet(rs);
                System.out.println("🔍 Município encontrado: " + m.getNome());
                return m;
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar município: " + e.getMessage());
        }
        System.out.println("⚠️ Município com ID " + id + " não encontrado.");
        return null;
    }

    // ============================================================
    // 🔍 SELECT BY REGIAO — Buscar por região
    // ============================================================
    public List<Municipio> buscarPorRegiao(String regiao) {
        List<Municipio> lista = new ArrayList<>();
        String sql = "SELECT * FROM TB_MUNICIPIO WHERE REGIAO = ? ORDER BY SCORE_UTOPIA ASC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, regiao);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapearResultSet(rs));
            }
            System.out.println("🔍 Municípios na região '" + regiao + "': " + lista.size());

        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar por região: " + e.getMessage());
        }
        return lista;
    }

    // ============================================================
    // ✏️ UPDATE — Atualizar score Utopia do município
    // ============================================================
    public boolean atualizarScore(int id, int novoScore) {
        String sql = "UPDATE TB_MUNICIPIO SET SCORE_UTOPIA = ? WHERE ID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, novoScore);
            ps.setInt(2, id);

            int linhas = ps.executeUpdate();
            System.out.println("✏️ Score atualizado para " + novoScore + " pts (ID: " + id + ")");
            return linhas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar score: " + e.getMessage());
            return false;
        }
    }

    // ============================================================
    // 🗑️ DELETE — Remover município
    // ============================================================
    public boolean deletar(int id) {
        String sql = "DELETE FROM TB_MUNICIPIO WHERE ID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            System.out.println("🗑️ Município ID " + id + " removido.");
            return linhas > 0;

        } catch (SQLException e) {
            System.err.println("❌ Erro ao deletar município: " + e.getMessage());
            return false;
        }
    }

    // ============================================================
    // 📊 QUERY ESTATÍSTICA — Média do Score por Região
    // ============================================================
    public void exibirEstatisticasPorRegiao() {
        String sql = """
            SELECT REGIAO,
                   COUNT(*)             AS TOTAL,
                   ROUND(AVG(SCORE_UTOPIA), 1) AS MEDIA_SCORE,
                   MIN(SCORE_UTOPIA)    AS MENOR_SCORE,
                   MAX(SCORE_UTOPIA)    AS MAIOR_SCORE,
                   ROUND(AVG(RISCO_ENCHENTES), 1) AS MEDIA_ENCHENTES
            FROM TB_MUNICIPIO
            GROUP BY REGIAO
            ORDER BY MEDIA_SCORE ASC
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n📊 ═══ ESTATÍSTICAS POR REGIÃO ═══");
            System.out.printf("%-15s | %5s | %6s | %5s | %5s | %8s%n",
                "REGIÃO", "TOTAL", "MÉDIA", "MIN", "MAX", "ENCHENTE");
            System.out.println("─".repeat(55));

            while (rs.next()) {
                System.out.printf("%-15s | %5d | %6.1f | %5d | %5d | %8.1f%%%n",
                    rs.getString("REGIAO"),
                    rs.getInt("TOTAL"),
                    rs.getDouble("MEDIA_SCORE"),
                    rs.getInt("MENOR_SCORE"),
                    rs.getInt("MAIOR_SCORE"),
                    rs.getDouble("MEDIA_ENCHENTES"));
            }

        } catch (SQLException e) {
            System.err.println("❌ Erro nas estatísticas: " + e.getMessage());
        }
    }

    // ============================================================
    // 🔧 HELPER PRIVADO — Mapear ResultSet → Municipio
    // ============================================================
    private Municipio mapearResultSet(ResultSet rs) throws SQLException {
        return new Municipio(
            rs.getInt("ID"),
            rs.getString("NOME"),
            rs.getString("REGIAO"),
            rs.getString("POPULACAO"),
            rs.getDouble("IDH"),
            rs.getInt("AREA_KM2"),
            rs.getInt("SCORE_UTOPIA"),
            rs.getInt("RISCO_ENCHENTES"),
            rs.getInt("COBERTURA_VERDE"),
            rs.getInt("INFRAESTRUTURA"),
            rs.getInt("SAUDE_PUBLICA"),
            rs.getInt("EDUCACAO")
        );
    }
}
