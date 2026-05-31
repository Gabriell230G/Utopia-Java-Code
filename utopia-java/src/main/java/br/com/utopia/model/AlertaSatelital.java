package br.com.utopia.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// ============================================================
// 🛰️ UTOPIA — Classe AlertaSatelital
// 📦 Representa um alerta gerado por dados de satélite
// 🎓 Conceitos: LocalDateTime, Enum, Encapsulamento
// ============================================================

public class AlertaSatelital {

    // 🔢 Enum de fonte do satélite
    public enum FonteSatelite {
        NASA_FIRMS,     // 🔥 Focos de calor
        SENTINEL_1,     // 🌊 Enchentes (SAR)
        SENTINEL_2,     // 🌿 Vegetação (NDVI)
        OPEN_METEO,     // 🌧️ Clima
        INT_CHARTER     // 🆘 Desastres
    }

    // 🔢 Enum de severidade
    public enum Severidade {
        CRITICO,  // ⚠️
        ATENCAO,  // ⚡
        INFO      // ℹ️
    }

    // 🔒 Atributos privados
    private int             id;
    private int             municipioId;
    private String          titulo;
    private String          descricao;
    private FonteSatelite   fonte;
    private Severidade      severidade;
    private LocalDateTime   dataHora;
    private boolean         ativo;

    // ============================================================
    // 🏗️ CONSTRUTOR
    // ============================================================
    public AlertaSatelital(int id, int municipioId, String titulo,
                           String descricao, FonteSatelite fonte,
                           Severidade severidade) {
        this.id          = id;
        this.municipioId = municipioId;
        this.titulo      = titulo;
        this.descricao   = descricao;
        this.fonte       = fonte;
        this.severidade  = severidade;
        this.dataHora    = LocalDateTime.now(); // 🕐 Timestamp automático
        this.ativo       = true;
    }

    public AlertaSatelital() {}

    // ============================================================
    // 📋 TOSTRING
    // ============================================================
    @Override
    public String toString() {
        String icon = severidade == Severidade.CRITICO ? "⚠️" :
                      severidade == Severidade.ATENCAO  ? "⚡" : "ℹ️";
        String dataFormatada = dataHora != null
            ? dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
            : "—";
        return icon + " [" + fonte + "] " + titulo +
               "\n   → " + descricao +
               "\n   📅 " + dataFormatada;
    }

    // ============================================================
    // 🔓 GETTERS E SETTERS
    // ============================================================
    public int           getId()                { return id; }
    public void          setId(int id)          { this.id = id; }

    public int           getMunicipioId()       { return municipioId; }
    public void          setMunicipioId(int m)  { this.municipioId = m; }

    public String        getTitulo()            { return titulo; }
    public void          setTitulo(String t)    { this.titulo = t; }

    public String        getDescricao()         { return descricao; }
    public void          setDescricao(String d) { this.descricao = d; }

    public FonteSatelite getFonte()             { return fonte; }
    public void          setFonte(FonteSatelite f){ this.fonte = f; }

    public Severidade    getSeveridade()        { return severidade; }
    public void          setSeveridade(Severidade s){ this.severidade = s; }

    public LocalDateTime getDataHora()          { return dataHora; }
    public void          setDataHora(LocalDateTime d){ this.dataHora = d; }

    public boolean       isAtivo()              { return ativo; }
    public void          setAtivo(boolean a)    { this.ativo = a; }
}
