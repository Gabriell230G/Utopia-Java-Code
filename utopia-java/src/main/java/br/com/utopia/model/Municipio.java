package br.com.utopia.model;

// ============================================================
// 🏙️ UTOPIA — Classe Municipio
// 📦 Representa um município do estado de São Paulo
// 🎓 Conceitos: Encapsulamento, Construtores, toString, OOP
// ============================================================

public class Municipio {

    // 🔒 Atributos privados — encapsulamento
    private int    id;
    private String nome;
    private String regiao;
    private String populacao;
    private double idh;
    private int    area;
    private int    scoreUtopia;

    // 📊 Indicadores de risco (dados satelitais NASA/ESA)
    private int riscoEnchentes;  // % risco — Sentinel-1
    private int coberturVerde;   // % área verde — Sentinel-2
    private int infraestrutura;  // % índice infra — IBGE
    private int saudePublica;    // % índice saúde — IBGE
    private int educacao;        // % índice educação — IBGE

    // ============================================================
    // 🏗️ CONSTRUTOR COMPLETO
    // ============================================================
    public Municipio(int id, String nome, String regiao, String populacao,
                     double idh, int area, int scoreUtopia,
                     int riscoEnchentes, int coberturaVerde,
                     int infraestrutura, int saudePublica, int educacao) {
        this.id              = id;
        this.nome            = nome;
        this.regiao          = regiao;
        this.populacao       = populacao;
        this.idh             = idh;
        this.area            = area;
        this.scoreUtopia     = scoreUtopia;
        this.riscoEnchentes  = riscoEnchentes;
        this.coberturVerde   = coberturaVerde;
        this.infraestrutura  = infraestrutura;
        this.saudePublica    = saudePublica;
        this.educacao        = educacao;
    }

    // 🏗️ CONSTRUTOR VAZIO — necessário para o DAO
    public Municipio() {}

    // ============================================================
    // 🔍 MÉTODO: Classificação do Score Utopia
    // ============================================================
    public String getClassificacao() {
        if (scoreUtopia >= 70) return "✅ BOM";
        if (scoreUtopia >= 55) return "⚡ MÉDIO";
        return "⚠️ CRÍTICO";
    }

    // ============================================================
    // 📋 TOSTRING — exibição no terminal
    // ============================================================
    @Override
    public String toString() {
        // 📐 Formato em linhas (sem caixa fechada): evita desalinhamento
        // causado por emojis e acentos, que ocupam larguras diferentes
        // no terminal. Cada rótulo é preenchido com String.format.
        String linha = "─".repeat(44);
        return "\n┌" + linha + "\n"
                + "  🏙️  [ID " + id + "]  " + nome + "  (" + regiao + ")\n"
                + "├" + linha + "\n"
                + String.format("  %-16s %s pts — %s%n", "📊 Score Utopia", scoreUtopia, getClassificacao())
                + String.format("  %-16s %s%n",          "👥 População",    populacao)
                + String.format("  %-16s %s%n",          "📈 IDH",          idh)
                + String.format("  %-16s %s%%%n",         "🌊 Enchentes",    riscoEnchentes)
                + String.format("  %-16s %s%%%n",         "🌿 Área Verde",   coberturVerde)
                + String.format("  %-16s %s%%%n",         "🏗️ Infraestrutura", infraestrutura)
                + String.format("  %-16s %s%%%n",         "🏥 Saúde",        saudePublica)
                + String.format("  %-16s %s%%",           "🎓 Educação",     educacao)
                + "\n└" + linha;
    }

    // ============================================================
    // 🔓 GETTERS E SETTERS
    // ============================================================
    public int    getId()              { return id; }
    public void   setId(int id)        { this.id = id; }

    public String getNome()            { return nome; }
    public void   setNome(String n)    { this.nome = n; }

    public String getRegiao()          { return regiao; }
    public void   setRegiao(String r)  { this.regiao = r; }

    public String getPopulacao()       { return populacao; }
    public void   setPopulacao(String p){ this.populacao = p; }

    public double getIdh()             { return idh; }
    public void   setIdh(double i)     { this.idh = i; }

    public int    getArea()            { return area; }
    public void   setArea(int a)       { this.area = a; }

    public int    getScoreUtopia()          { return scoreUtopia; }
    public void   setScoreUtopia(int s)     { this.scoreUtopia = s; }

    public int    getRiscoEnchentes()       { return riscoEnchentes; }
    public void   setRiscoEnchentes(int r)  { this.riscoEnchentes = r; }

    public int    getCoberturaVerde()       { return coberturVerde; }
    public void   setCoberturaVerde(int v)  { this.coberturVerde = v; }

    public int    getInfraestrutura()       { return infraestrutura; }
    public void   setInfraestrutura(int i)  { this.infraestrutura = i; }

    public int    getSaudePublica()         { return saudePublica; }
    public void   setSaudePublica(int s)    { this.saudePublica = s; }

    public int    getEducacao()             { return educacao; }
    public void   setEducacao(int e)        { this.educacao = e; }
}