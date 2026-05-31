-- ============================================================
-- UTOPIA - Script DDL (H2 em modo Oracle)
-- Criacao de tabelas, sequences, constraints e indices
-- Conceitos: DDL, Sequences, Constraints, FK, Indices
-- ------------------------------------------------------------
-- Observacao: este script roda no H2 em MODE=Oracle.
-- Os dados iniciais NAO sao inseridos aqui: a classe Main
-- ja popula os municipios via MunicipioDAO.inserir().
-- IF NOT EXISTS evita erro ao rodar o programa varias vezes.
-- ============================================================

-- SEQUENCES (geracao automatica de IDs)
CREATE SEQUENCE IF NOT EXISTS SEQ_MUNICIPIO   START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE IF NOT EXISTS SEQ_RECOMENDACAO START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE IF NOT EXISTS SEQ_ALERTA       START WITH 1 INCREMENT BY 1;

-- ============================================================
-- TABELA: TB_MUNICIPIO
-- ============================================================
CREATE TABLE IF NOT EXISTS TB_MUNICIPIO (
    ID               NUMBER(10)     PRIMARY KEY,
    NOME             VARCHAR2(100)  NOT NULL,
    REGIAO           VARCHAR2(50)   NOT NULL,
    POPULACAO        VARCHAR2(20),
    IDH              NUMBER(5,3),
    AREA_KM2         NUMBER(10),
    SCORE_UTOPIA     NUMBER(3)      CHECK (SCORE_UTOPIA BETWEEN 0 AND 100),
    RISCO_ENCHENTES  NUMBER(3)      CHECK (RISCO_ENCHENTES BETWEEN 0 AND 100),
    COBERTURA_VERDE  NUMBER(3)      CHECK (COBERTURA_VERDE BETWEEN 0 AND 100),
    INFRAESTRUTURA   NUMBER(3)      CHECK (INFRAESTRUTURA  BETWEEN 0 AND 100),
    SAUDE_PUBLICA    NUMBER(3)      CHECK (SAUDE_PUBLICA   BETWEEN 0 AND 100),
    EDUCACAO         NUMBER(3)      CHECK (EDUCACAO        BETWEEN 0 AND 100),
    DT_CRIACAO       TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    DT_ATUALIZACAO   TIMESTAMP      DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS IDX_MUN_REGIAO ON TB_MUNICIPIO(REGIAO);
CREATE INDEX IF NOT EXISTS IDX_MUN_SCORE  ON TB_MUNICIPIO(SCORE_UTOPIA);

-- ============================================================
-- TABELA: TB_RECOMENDACAO
-- ============================================================
CREATE TABLE IF NOT EXISTS TB_RECOMENDACAO (
    ID               NUMBER(10)     PRIMARY KEY,
    MUNICIPIO_ID     NUMBER(10)     NOT NULL,
    TIPO             VARCHAR2(30)   NOT NULL,
    DESCRICAO        VARCHAR2(500),
    PRIORIDADE       VARCHAR2(15)   NOT NULL
                     CHECK (PRIORIDADE IN ('CRITICA','URGENTE','ESTRATEGICA')),
    CUSTO_ESTIMADO   VARCHAR2(30),
    PRAZO_ESTIMADO   VARCHAR2(30),
    IMPACTO_SCORE    NUMBER(5,2),
    DT_CRIACAO       TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT FK_REC_MUNICIPIO
        FOREIGN KEY (MUNICIPIO_ID)
        REFERENCES TB_MUNICIPIO(ID)
        ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS IDX_REC_MUNICIPIO  ON TB_RECOMENDACAO(MUNICIPIO_ID);
CREATE INDEX IF NOT EXISTS IDX_REC_PRIORIDADE ON TB_RECOMENDACAO(PRIORIDADE);

-- ============================================================
-- TABELA: TB_ALERTA_SATELITAL
-- ============================================================
CREATE TABLE IF NOT EXISTS TB_ALERTA_SATELITAL (
    ID               NUMBER(10)     PRIMARY KEY,
    MUNICIPIO_ID     NUMBER(10)     NOT NULL,
    TITULO           VARCHAR2(200)  NOT NULL,
    DESCRICAO        VARCHAR2(1000),
    FONTE            VARCHAR2(30)   NOT NULL
                     CHECK (FONTE IN (
                         'NASA_FIRMS','SENTINEL_1','SENTINEL_2',
                         'OPEN_METEO','INT_CHARTER'
                     )),
    SEVERIDADE       VARCHAR2(10)   NOT NULL
                     CHECK (SEVERIDADE IN ('CRITICO','ATENCAO','INFO')),
    ATIVO            CHAR(1)        DEFAULT 'S'
                     CHECK (ATIVO IN ('S','N')),
    DT_ALERTA        TIMESTAMP      DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT FK_ALERTA_MUNICIPIO
        FOREIGN KEY (MUNICIPIO_ID)
        REFERENCES TB_MUNICIPIO(ID)
        ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS IDX_ALERTA_MUNICIPIO  ON TB_ALERTA_SATELITAL(MUNICIPIO_ID);
CREATE INDEX IF NOT EXISTS IDX_ALERTA_SEVERIDADE ON TB_ALERTA_SATELITAL(SEVERIDADE);
CREATE INDEX IF NOT EXISTS IDX_ALERTA_ATIVO      ON TB_ALERTA_SATELITAL(ATIVO);

-- ============================================================
-- VIEW: Estatisticas por regiao
-- ============================================================
CREATE OR REPLACE VIEW VW_STATS_REGIAO AS
SELECT
    REGIAO,
    COUNT(*)                        AS TOTAL_MUNICIPIOS,
    ROUND(AVG(SCORE_UTOPIA), 1)     AS MEDIA_SCORE,
    MIN(SCORE_UTOPIA)               AS MENOR_SCORE,
    MAX(SCORE_UTOPIA)               AS MAIOR_SCORE,
    ROUND(AVG(RISCO_ENCHENTES), 1)  AS MEDIA_ENCHENTES,
    ROUND(AVG(COBERTURA_VERDE), 1)  AS MEDIA_VERDE,
    ROUND(AVG(INFRAESTRUTURA), 1)   AS MEDIA_INFRA,
    ROUND(AVG(SAUDE_PUBLICA), 1)    AS MEDIA_SAUDE,
    ROUND(AVG(EDUCACAO), 1)         AS MEDIA_EDUCACAO
FROM TB_MUNICIPIO
GROUP BY REGIAO;
