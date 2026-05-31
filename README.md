<div align="center">

# 🛰️ UTOPIA
### Urban Intelligence Platform — Inteligência Espacial para Cidades

[![FIAP](https://img.shields.io/badge/🎓_FIAP-Global_Solution_2026-red?style=for-the-badge)](#)
[![Java](https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](#)
[![H2](https://img.shields.io/badge/Banco_H2-09476B?style=for-the-badge&logo=h2&logoColor=white)](#)

**Solução desenvolvida para o Global Solution 2026 — Desafio Space Connect**
Traduzindo dados de satélite em decisões urbanas para cidades mais inteligentes e resilientes.

</div>

---

## 🗂️ Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [O Problema](#-o-problema)
- [A Solução](#-a-solução)
- [Funcionalidades](#-funcionalidades)
- [Índice Utopia](#-índice-utopia)
- [Modelo do Banco de Dados](#-modelo-do-banco-de-dados)
- [Conceitos Aplicados](#-conceitos-do-1º-semestre-aplicados)
- [Tecnologias](#-tecnologias-utilizadas)
- [Como Executar](#-como-executar)
- [Roadmap](#-roadmap)
- [Desenvolvedor](#-desenvolvedor)

---

## 🛰️ Sobre o Projeto

Vivemos a maior corrida espacial da história. Neste exato momento, satélites da **NASA** e da **ESA** fotografam cada centímetro do planeta — sabem onde vai alagar, onde falta área verde, onde falta hospital.

O problema nunca foi a falta de dados. É que **ninguém traduz o espaço para a cidade**.

O **UTOPIA** é uma plataforma de inteligência urbana que conecta dados orbitais aos desafios reais dos municípios. Ela calcula um índice de qualidade de vida urbana, identifica onde intervir, projeta cenários futuros e emite alertas — transformando imagens de satélite em **decisões de gestão pública**.

---

## 🎯 O Problema

Municípios brasileiros sofrem com enchentes, falta de planejamento e ausência de dados consolidados para decisão. Os dados de satélite existem e são públicos, mas chegam de forma técnica e fragmentada, inacessível ao gestor municipal.

| Desafio | Realidade |
|---------|-----------|
| 🌊 Enchentes recorrentes | Falta previsão e priorização de obras de drenagem |
| 🌿 Déficit de área verde | Sem mapeamento de onde criar parques |
| 🏥 Infraestrutura desigual | Decisões sem base em indicadores comparáveis |
| 📊 Dados dispersos | Informação orbital não traduzida para a gestão |

---

## 💡 A Solução

O UTOPIA consolida indicadores municipais (infraestrutura, saúde, educação, área verde e risco de enchentes) em um **Índice Utopia de 0 a 100**, e a partir dele:

- **Diagnostica** o estado atual de cada município
- **Recomenda** intervenções priorizadas (drenagem, parques, hospitais...) com custo e impacto estimados
- **Projeta** cenários para 2030 com e sem intervenção
- **Alerta** sobre riscos detectados por dados satelitais

---

## ⚙️ Funcionalidades

| Funcionalidade | Descrição |
|----------------|-----------|
| 📋 **Cadastro e listagem de municípios** | CRUD completo persistido em banco de dados |
| 📊 **Cálculo do Índice Utopia** | Média ponderada de 5 indicadores urbanos (0–100) |
| 🏗️ **Geração de recomendações** | Sugestões automáticas de intervenção por prioridade, custo e impacto |
| 📈 **Projeção 2030** | Cenários comparativos com e sem investimento |
| 🗺️ **Estatísticas por região** | Consultas agregadas (média, mínimo, máximo) com `GROUP BY` |
| ✏️ **Atualização de score** | Operação de UPDATE no banco |
| 🌐 **Integração com API do IBGE** | Consumo da API pública de localidades via `HttpClient` |
| 🛰️ **Simulação de dados satelitais** | Estrutura para NASA FIRMS / ESA Copernicus |

---

## 📊 Índice Utopia

Cada município recebe uma pontuação de **0 a 100** calculada por média ponderada:

```
Score = (Infraestrutura  × 25%) +
        (Saúde Pública   × 25%) +
        (Educação        × 20%) +
        (Área Verde      × 15%) +
        ((100 − Risco Enchentes) × 15%)
```

> O risco de enchentes entra invertido: quanto **menor** o risco, **maior** o score.

| Faixa | Classificação |
|-------|---------------|
| 🟢 70–100 | BOM |
| 🟡 55–69 | MÉDIO |
| 🔴 0–54 | CRÍTICO |

---

## 🗄️ Modelo do Banco de Dados

Modelagem relacional com **3 tabelas**, sequences, constraints `CHECK`, chaves estrangeiras com `ON DELETE CASCADE`, índices de performance e uma view de estatísticas. As tabelas são criadas automaticamente ao iniciar a aplicação.

```
TB_MUNICIPIO
├── ID (PK, SEQ_MUNICIPIO)
├── NOME, REGIAO, POPULACAO, IDH, AREA_KM2
├── SCORE_UTOPIA (0–100)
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

## 🎓 Conceitos do 1º Semestre Aplicados

| Conceito | Onde aparece |
|----------|--------------|
| ✅ Encapsulamento | Classes do pacote `model` (atributos privados + getters/setters) |
| ✅ Construtores | `Municipio`, `Recomendacao`, `AlertaSatelital` |
| ✅ `toString()` | Exibição formatada no terminal |
| ✅ Enum | `Prioridade`, `FonteSatelite`, `Severidade` |
| ✅ ArrayList / List | DAOs e Service |
| ✅ Tratamento de exceções | `try/catch` em todos os DAOs e na conexão |
| ✅ JDBC / PreparedStatement | CRUD em `MunicipioDAO` (SELECT, INSERT, UPDATE, DELETE) |
| ✅ Padrão DAO | `MunicipioDAO`, `RecomendacaoDAO` |
| ✅ Padrão Singleton | `DatabaseConnection` |
| ✅ HttpClient (Java 11+) | `IbgeApiService` (consumo de API REST) |
| ✅ Scanner | Menu interativo em `Main` |
| ✅ Switch expression | Navegação do menu |
| ✅ Text blocks (Java 15+) | Queries SQL |

---

## 🛠️ Tecnologias Utilizadas

![Java](https://img.shields.io/badge/Java_17-ED8B00?style=flat&logo=openjdk&logoColor=white)
![H2](https://img.shields.io/badge/H2_Database-09476B?style=flat&logo=h2&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=flat&logo=oracle&logoColor=white)
![IntelliJ](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=flat&logo=intellijidea&logoColor=white)

### APIs & Dados
![IBGE](https://img.shields.io/badge/API_IBGE-1B5E20?style=flat)
![NASA](https://img.shields.io/badge/NASA_FIRMS-0B3D91?style=flat&logo=nasa&logoColor=white)
![ESA](https://img.shields.io/badge/ESA_Copernicus-003247?style=flat)

> O projeto usa **H2 em modo de compatibilidade Oracle**: a sintaxe SQL
> (sequences, `VARCHAR2`, `NUMBER`, `CHECK`) é a mesma do Oracle, permitindo
> migração direta para um Oracle real sem reescrever os DAOs.

---

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- IntelliJ IDEA

### Passos

```bash
# Clone o repositório
git clone https://github.com/Gabriell230G/utopia-fiap.git

# Acesse a pasta
cd utopia-fiap
```

No IntelliJ:

1. **File → Open** e selecione a pasta do projeto.
2. ⚠️ **Passo essencial** — adicione o driver H2 como biblioteca:
   ```
   Botão direito em lib/h2-2.2.224.jar → Add as Library... → OK
   ```
   > Sem este passo, o programa mostra "Driver H2 não encontrado".
   > Caso o `.jar` não esteja em `lib`, baixe em
   > https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar
3. Botão direito em `Main.java` → **Run 'Main.main()'**.

As tabelas são criadas automaticamente e o banco fica salvo na pasta `data/`.
Para zerar o banco, basta apagar a pasta `data/` e rodar novamente.

### Funcionalidades pelo menu
| Opção | Operação de banco demonstrada |
|-------|-------------------------------|
| 1 | SELECT (listar todos) |
| 2 | SELECT por ID |
| 4 | INSERT (salva recomendações) |
| 5 | Consulta agregada com GROUP BY |
| 8 | UPDATE (atualizar score) |

---

## 📋 Roadmap

```
✅ Backend orientado a objetos em Java
✅ Persistência em banco de dados (CRUD completo)
✅ Cálculo do Índice Utopia e geração de recomendações
✅ Projeção 2030 e estatísticas por região
✅ Integração com API pública do IBGE

🔜 Próximas evoluções
   ├── Interface gráfica (JavaFX / Web)
   ├── Integração real com NASA FIRMS e ESA Copernicus
   ├── Migração para Oracle em nuvem
   ├── API REST com Spring Boot
   └── Mapa interativo de municípios
```

---

## 👨‍💻 Desenvolvedor

<div align="center">

**Gabriel Vasconcellos Gomes**
FIAP — Sistemas de Informação · 2026

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Conectar-0077B5?style=for-the-badge&logo=linkedin)](https://www.linkedin.com/in/gabriel-vasconcellos-gomes-76a246246/)
[![Email](https://img.shields.io/badge/Email-Contato-D14836?style=for-the-badge&logo=gmail)](mailto:gabriel.gomes0410@gmail.com)
[![GitHub](https://img.shields.io/badge/GitHub-Perfil-181717?style=for-the-badge&logo=github)](https://github.com/Gabriell230G)

</div>

---

<div align="center">

**🛰️ UTOPIA** · FIAP Global Solution 2026 · Desafio Space Connect

*Toda cidade quer ser uma Utopia. Nós traduzimos os dados para ela chegar lá.*

</div>
