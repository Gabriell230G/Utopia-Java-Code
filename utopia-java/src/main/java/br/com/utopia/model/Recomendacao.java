package br.com.utopia.model;

// ============================================================
// 🏗️ UTOPIA — Classe Recomendacao
// 📦 Representa uma recomendação de intervenção urbana
// 🎓 Conceitos: Herança, Encapsulamento, Enum de prioridade
// ============================================================

public class Recomendacao {

    // 🔢 Enum de prioridade — organiza as intervenções
    public enum Prioridade {
        CRITICA,   // 🔴 0-12 meses
        URGENTE,   // 🟡 1-3 anos
        ESTRATEGICA // 🔵 3-10 anos
    }

    // 🔒 Atributos privados
    private int        id;
    private int        municipioId;   // 🔗 FK — referência ao município
    private String     tipo;          // ex: "DRENAGEM", "PARQUE", "HOSPITAL"
    private String     descricao;
    private Prioridade prioridade;
    private String     custoEstimado;
    private String     prazoEstimado;
    private double     impactoScore;  // 📈 quanto melhora o Índice Utopia

    // ============================================================
    // 🏗️ CONSTRUTOR COMPLETO
    // ============================================================
    public Recomendacao(int id, int municipioId, String tipo, String descricao,
                        Prioridade prioridade, String custoEstimado,
                        String prazoEstimado, double impactoScore) {
        this.id            = id;
        this.municipioId   = municipioId;
        this.tipo          = tipo;
        this.descricao     = descricao;
        this.prioridade    = prioridade;
        this.custoEstimado = custoEstimado;
        this.prazoEstimado = prazoEstimado;
        this.impactoScore  = impactoScore;
    }

    public Recomendacao() {}

    // ============================================================
    // 📋 TOSTRING
    // ============================================================
    @Override
    public String toString() {
        String icon = prioridade == Prioridade.CRITICA   ? "🔴" :
                      prioridade == Prioridade.URGENTE   ? "🟡" : "🔵";
        return icon + " [" + tipo + "] " + descricao +
               " | Custo: " + custoEstimado +
               " | Prazo: " + prazoEstimado +
               " | Impacto: +" + impactoScore + " pts";
    }

    // ============================================================
    // 🔓 GETTERS E SETTERS
    // ============================================================
    public int        getId()                    { return id; }
    public void       setId(int id)              { this.id = id; }

    public int        getMunicipioId()           { return municipioId; }
    public void       setMunicipioId(int m)      { this.municipioId = m; }

    public String     getTipo()                  { return tipo; }
    public void       setTipo(String t)          { this.tipo = t; }

    public String     getDescricao()             { return descricao; }
    public void       setDescricao(String d)     { this.descricao = d; }

    public Prioridade getPrioridade()            { return prioridade; }
    public void       setPrioridade(Prioridade p){ this.prioridade = p; }

    public String     getCustoEstimado()         { return custoEstimado; }
    public void       setCustoEstimado(String c) { this.custoEstimado = c; }

    public String     getPrazoEstimado()         { return prazoEstimado; }
    public void       setPrazoEstimado(String p) { this.prazoEstimado = p; }

    public double     getImpactoScore()          { return impactoScore; }
    public void       setImpactoScore(double i)  { this.impactoScore = i; }
}
