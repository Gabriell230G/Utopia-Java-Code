# 🛰️ UTOPIA — Urban Intelligence Platform
### Backend Java + H2 | FIAP Global Solution 2026

---

## 📁 ESTRUTURA DO PROJETO

```
utopia-java/
├── 📁 lib/
│   └── h2-2.2.224.jar             ← 🔌 Driver do banco H2 (essencial!)
│
├── 📁 database/
│   └── create_tables.sql          ← 🗄️ Script SQL (referência/documentação)
│
└── 📁 src/main/java/br/com/utopia/
    ├── 📁 model/
    │   ├── Municipio.java          ← 🏙️ Entidade principal
    │   ├── Recomendacao.java       ← 🏗️ Intervenções urbanas
    │   └── AlertaSatelital.java    ← 🛰️ Alertas NASA/ESA
    │
    ├── 📁 dao/
    │   ├── MunicipioDAO.java       ← 🗄️ CRUD completo
    │   └── RecomendacaoDAO.java    ← 🗄️ CRUD recomendações
    │
    ├── 📁 service/
    │   └── AnaliseService.java     ← ⚙️ Lógica de negócio
    │
    ├── 📁 api/
    │   └── IbgeApiService.java     ← 🌐 Consumo API IBGE
    │
    ├── 📁 util/
    │   └── DatabaseConnection.java ← 🔌 Singleton + conexão H2
    │
    └── 📁 main/
        └── Main.java               ← 🚀 Ponto de entrada
```

---

## 🚀 COMO RODAR NO INTELLIJ

### 1️⃣ Pré-requisitos
- Java 17+
- IntelliJ IDEA
- **Não precisa instalar banco de dados**, o H2 roda embarcado, local e offline.

### 2️⃣ ⚠️ PASSO ESSENCIAL: adicionar o driver H2 como biblioteca
O projeto usa o arquivo `lib/h2-2.2.224.jar`. Para o IntelliJ reconhecê-lo,
faça **uma única vez**:

```
Botão direito em lib/h2-2.2.224.jar → Add as Library... → OK
```

> ⚠️ **Sem este passo o programa NÃO conecta** e mostra o erro
> "Driver H2 não encontrado". Só colocar o arquivo na pasta NÃO basta —
> é obrigatório fazer o "Add as Library".

> 💡 Se o arquivo não estiver na pasta `lib`, baixe em:
> https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
> e salve com o nome exato `h2-2.2.224.jar`.

### 3️⃣ Rodar
Clique com botão direito em `Main.java` → **Run 'Main.main()'**

As tabelas são criadas automaticamente pelo código e o banco fica salvo
na pasta `data/` (gerada na primeira execução).

---

## 🎓 CONCEITOS DO 1º SEMESTRE UTILIZADOS

| Conceito | Onde aparece |
|---|---|
| ✅ Encapsulamento | Todas as classes model (private + getters/setters) |
| ✅ Construtores | Municipio, Recomendacao, AlertaSatelital |
| ✅ toString() | Exibição formatada no terminal |
| ✅ Enum | Prioridade, FonteSatelite, Severidade |
| ✅ ArrayList / List | MunicipioDAO, RecomendacaoDAO |
| ✅ Tratamento de exceções | try/catch em todos os DAOs |
| ✅ JDBC / PreparedStatement | MunicipioDAO (SELECT, INSERT, UPDATE, DELETE) |
| ✅ Padrão DAO | MunicipioDAO, RecomendacaoDAO |
| ✅ Padrão Singleton | DatabaseConnection |
| ✅ HttpClient (Java 11+) | IbgeApiService |
| ✅ Scanner | Menu interativo em Main.java |
| ✅ Switch expression | Navegação do menu |
| ✅ Text blocks (Java 15+) | SQL queries |

---

## 🗄️ MODELO DO BANCO

```
TB_MUNICIPIO
├── ID (PK, SEQ_MUNICIPIO)
├── NOME, REGIAO, POPULACAO, IDH, AREA_KM2
├── SCORE_UTOPIA (0-100)
├── RISCO_ENCHENTES, COBERTURA_VERDE (%)
├── INFRAESTRUTURA, SAUDE_PUBLICA, EDUCACAO (%)
└── DT_CRIACAO, DT_ATUALIZACAO

TB_RECOMENDACAO
├── ID (PK, SEQ_RECOMENDACAO)
├── MUNICIPIO_ID (FK → TB_MUNICIPIO)
├── TIPO, DESCRICAO
├── PRIORIDADE (CRITICA | URGENTE | ESTRATEGICA)
├── CUSTO_ESTIMADO, PRAZO_ESTIMADO, IMPACTO_SCORE
└── DT_CRIACAO

TB_ALERTA_SATELITAL
├── ID (PK, SEQ_ALERTA)
├── MUNICIPIO_ID (FK → TB_MUNICIPIO)
├── TITULO, DESCRICAO
├── FONTE (NASA_FIRMS | SENTINEL_1 | SENTINEL_2 | ...)
├── SEVERIDADE (CRITICO | ATENCAO | INFO)
├── ATIVO (S/N)
└── DT_ALERTA
```

---

## 🌐 APIs INTEGRADAS

| API | Dados | Custo |
|---|---|---|
| 🇧🇷 IBGE | Municípios, população, IDH | Gratuita |
| 🚀 NASA FIRMS | Focos de calor, incêndios | Gratuita |
| 🌍 ESA Copernicus | NDVI, enchentes (SAR) | Gratuita |
| 🌧️ Open-Meteo | Clima, precipitação | Gratuita |

---

## 📊 FÓRMULA DO ÍNDICE UTOPIA

```
Score = (Infraestrutura × 25%) +
        (Saúde Pública  × 25%) +
        (Educação       × 20%) +
        (Área Verde     × 15%) +
        ((100 - Risco Enchentes) × 15%)
```

---

*🛰️ UTOPIA · FIAP Global Solution 2026 · São Paulo, Brasil*