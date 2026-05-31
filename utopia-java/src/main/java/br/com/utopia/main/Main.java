package br.com.utopia.main;

import br.com.utopia.api.IbgeApiService;
import br.com.utopia.dao.MunicipioDAO;
import br.com.utopia.dao.RecomendacaoDAO;
import br.com.utopia.model.Municipio;
import br.com.utopia.model.Recomendacao;
import br.com.utopia.service.AnaliseService;
import br.com.utopia.util.DatabaseConnection;

import java.util.List;
import java.util.Scanner;

// ============================================================
// 🚀 UTOPIA — Main (Ponto de Entrada)
// 📦 Menu interativo no terminal + demonstração do sistema
// 🎓 Conceitos: Scanner, loops, switch, integração completa
// ============================================================

public class Main {

    // 🎨 Cores ANSI para o terminal
    static final String RESET  = "\u001B[0m";
    static final String CYAN   = "\u001B[36m";
    static final String GREEN  = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String RED    = "\u001B[31m";
    static final String BOLD   = "\u001B[1m";

    // 🧩 DAOs e Services
    static MunicipioDAO    municipioDAO    = new MunicipioDAO();
    static RecomendacaoDAO recomendacaoDAO = new RecomendacaoDAO();
    static IbgeApiService  ibgeService     = new IbgeApiService();
    static Scanner         scanner         = new Scanner(System.in);

    // ============================================================
    // 🚀 MÉTODO MAIN — inicia o sistema
    // ============================================================
    public static void main(String[] args) {
        exibirBanner();
        popularBancoDeDados(); // 🌱 Popula com dados iniciais
        menuPrincipal();
        DatabaseConnection.fecharConexao();
    }

    // ============================================================
    // 🎨 BANNER de inicialização
    // ============================================================
    static void exibirBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                                                      ║");
        System.out.println("║   ██╗   ██╗████████╗ ██████╗ ██████╗ ██╗ █████╗      ║");
        System.out.println("║   ██║   ██║╚══██╔══╝██╔═══██╗██╔══██╗██║██╔══██╗     ║");
        System.out.println("║   ██║   ██║   ██║   ██║   ██║██████╔╝██║███████║     ║");
        System.out.println("║   ██║   ██║   ██║   ██║   ██║██╔═══╝ ██║██╔══██║     ║");
        System.out.println("║   ╚██████╔╝   ██║   ╚██████╔╝██║     ██║██║  ██║     ║");
        System.out.println("║    ╚═════╝    ╚═╝    ╚═════╝ ╚═╝     ╚═╝╚═╝  ╚═╝     ║");
        System.out.println("║                                                      ║");
        System.out.println("║        🛰️  Urban Intelligence Platform               ║");
        System.out.println("║        📡 NASA · ESA · IBGE · Oracle DB              ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println(RESET);
        System.out.println("🔌 Inicializando sistema...\n");

        // ✅ Testa conexão com Oracle
        if (DatabaseConnection.testarConexao()) {
            System.out.println(GREEN + "✅ Banco Oracle conectado com sucesso!" + RESET);
        } else {
            System.out.println(YELLOW + "⚠️  Banco offline — rodando em modo simulação" + RESET);
        }
    }

    // ============================================================
    // 🌱 POPULAR BANCO — insere dados iniciais
    // ============================================================
    static void popularBancoDeDados() {
        System.out.println("\n🌱 Populando banco de dados com municípios de SP...");

        // 🚦 Se o banco já tiver dados, não insere de novo (evita duplicar ao rodar 2x)
        if (!municipioDAO.listarTodos().isEmpty()) {
            System.out.println(GREEN + "ℹ️  Banco já populado — pulando inserção." + RESET);
            return;
        }

        // 📋 Lista dos municípios monitorados pela Utopia
        Municipio[] municipios = {
                new Municipio(0,"Carapicuíba","Grande SP","393K",0.749,35, 45,78,4, 50,42,47),
                new Municipio(0,"Diadema",    "Grande SP","420K",0.757,31, 49,72,5, 55,45,51),
                new Municipio(0,"Mauá",       "Grande SP","468K",0.766,62, 52,64,6, 58,48,54),
                new Municipio(0,"Guarulhos",  "Grande SP","1.4M",0.763,319,54,55,8, 61,49,55),
                new Municipio(0,"Osasco",     "Grande SP","696K",0.776,65, 58,61,7, 65,54,60),
                new Municipio(0,"São Paulo",  "Grande SP","12.3M",0.805,1521,61,68,12,72,58,65),
                new Municipio(0,"São Bernardo","Grande SP","844K",0.805,409,66,48,14,70,63,68),
                new Municipio(0,"Santo André","Grande SP","720K",0.815,175,71,44,16,74,68,73),
                new Municipio(0,"Campinas",   "Interior","1.2M",0.805,795,69,40,18,78,72,74),
                new Municipio(0,"Sorocaba",   "Interior","694K",0.798,449,70,38,20,73,67,72),
                new Municipio(0,"Ribeirão Preto","Interior","718K",0.800,650,73,32,22,76,78,75),
                new Municipio(0,"S.J. dos Campos","Vale/Litoral","729K",0.807,1099,75,28,25,80,74,77),
                new Municipio(0,"Santos",     "Vale/Litoral","433K",0.840,280,78,52,28,82,80,79),
        };

        for (Municipio m : municipios) {
            // 🧮 Recalcula o score com a fórmula antes de salvar
            m.setScoreUtopia(AnaliseService.calcularIndiceUtopia(m));
            municipioDAO.inserir(m);
        }

        System.out.println(GREEN + "\n✅ Banco populado com " + municipios.length + " municípios!" + RESET);
    }

    // ============================================================
    // 📋 MENU PRINCIPAL
    // ============================================================
    static void menuPrincipal() {
        boolean rodando = true;

        while (rodando) {
            System.out.println(CYAN + BOLD + "\n╔═══════════════════════════════════╗");
            System.out.println("║       🏙️  MENU PRINCIPAL          ║");
            System.out.println("╠═══════════════════════════════════╣");
            System.out.println("║  1️⃣  Listar todos os municípios   ║");
            System.out.println("║  2️⃣  Buscar município por ID      ║");
            System.out.println("║  3️⃣  Buscar por região            ║");
            System.out.println("║  4️⃣  Gerar recomendações          ║");
            System.out.println("║  5️⃣  Ver estatísticas por região  ║");
            System.out.println("║  6️⃣  Projeção 2030                ║");
            System.out.println("║  7️⃣  Consultar API IBGE           ║");
            System.out.println("║  8️⃣  Atualizar score (UPDATE)     ║");
            System.out.println("║  0️⃣  Sair                         ║");
            System.out.println("╚═══════════════════════════════════╝" + RESET);
            System.out.print("👉 Escolha uma opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {

                // ── 1️⃣ LISTAR TODOS ──────────────────────────────
                case "1" -> {
                    System.out.println("\n📋 Listando todos os municípios...");
                    List<Municipio> todos = municipioDAO.listarTodos();
                    todos.forEach(System.out::println);
                }

                // ── 2️⃣ BUSCAR POR ID ─────────────────────────────
                case "2" -> {
                    // 📋 Mostra a lista resumida (ID + nome) para o usuário escolher
                    listarResumido();
                    System.out.print("🔍 Digite o ID do município: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        Municipio m = municipioDAO.buscarPorId(id);
                        if (m != null) System.out.println(m);
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "❌ ID inválido." + RESET);
                    }
                }

                // ── 3️⃣ BUSCAR POR REGIÃO ─────────────────────────
                case "3" -> {
                    System.out.println("🗺️  Regiões disponíveis: Grande SP | Interior | Vale/Litoral");
                    System.out.print("🔍 Digite a região: ");
                    String regiao = normalizarRegiao(scanner.nextLine().trim());
                    List<Municipio> porRegiao = municipioDAO.buscarPorRegiao(regiao);
                    if (porRegiao.isEmpty()) {
                        System.out.println(YELLOW + "⚠️  Nenhum município encontrado para essa região." + RESET);
                    } else {
                        porRegiao.forEach(System.out::println);
                    }
                }

                // ── 4️⃣ GERAR RECOMENDAÇÕES ────────────────────────
                case "4" -> {
                    listarResumido();
                    System.out.print("🏗️  ID do município para análise: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        Municipio m = municipioDAO.buscarPorId(id);
                        if (m != null) {
                            List<Recomendacao> recs = AnaliseService.gerarRecomendacoes(m);
                            System.out.println("\n📋 RECOMENDAÇÕES GERADAS:");
                            recs.forEach(r -> {
                                System.out.println("  " + r);
                                recomendacaoDAO.inserir(r); // 💾 Salva no banco
                            });
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "❌ ID inválido." + RESET);
                    }
                }

                // ── 5️⃣ ESTATÍSTICAS ──────────────────────────────
                case "5" -> municipioDAO.exibirEstatisticasPorRegiao();

                // ── 6️⃣ PROJEÇÃO 2030 ─────────────────────────────
                case "6" -> {
                    listarResumido();
                    System.out.print("📈 ID do município para projeção: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        Municipio m = municipioDAO.buscarPorId(id);
                        if (m != null) AnaliseService.exibirProjecao2030(m);
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "❌ ID inválido." + RESET);
                    }
                }

                // ── 7️⃣ API IBGE ──────────────────────────────────
                case "7" -> {
                    System.out.println("🌐 Consultando API do IBGE...");
                    String dados = ibgeService.buscarMunicipiosSP();
                    if (dados != null) {
                        // 📊 Exibe os primeiros 300 caracteres do JSON
                        System.out.println("📦 Resposta IBGE (primeiros 300 chars):");
                        System.out.println(dados.substring(0, Math.min(300, dados.length())) + "...");
                    }
                    // 🛰️ Simula dados satelitais
                    System.out.println(ibgeService.simularDadosSatelitais("São Paulo"));
                }

                // ── 8️⃣ UPDATE SCORE ──────────────────────────────
                case "8" -> {
                    listarResumido();
                    System.out.print("✏️  ID do município: ");
                    try {
                        int id    = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("📊 Novo score (0-100): ");
                        int score = Integer.parseInt(scanner.nextLine().trim());
                        municipioDAO.atualizarScore(id, score);
                    } catch (NumberFormatException e) {
                        System.out.println(RED + "❌ Valor inválido." + RESET);
                    }
                }

                // ── 0️⃣ SAIR ──────────────────────────────────────
                case "0" -> {
                    System.out.println(CYAN + "\n🛰️  Encerrando UTOPIA...");
                    System.out.println("✅ Até logo!" + RESET);
                    rodando = false;
                }

                default -> System.out.println(YELLOW + "⚠️  Opção inválida. Tente novamente." + RESET);
            }
        }
    }

    // ============================================================
    // 📋 HELPER — Lista resumida (ID + nome + score) para escolha
    // ============================================================
    static void listarResumido() {
        List<Municipio> todos = municipioDAO.listarTodos();
        if (todos.isEmpty()) {
            System.out.println(YELLOW + "⚠️  Nenhum município cadastrado ainda." + RESET);
            return;
        }
        System.out.println(CYAN + "\n📋 Municípios disponíveis:" + RESET);
        for (Municipio m : todos) {
            System.out.printf("   ID %-3d → %-18s (%s) — %d pts%n",
                    m.getId(), m.getNome(), m.getRegiao(), m.getScoreUtopia());
        }
        System.out.println();
    }

    // ============================================================
    // 🗺️ HELPER — Normaliza a região digitada (aceita variações)
    // ============================================================
    static String normalizarRegiao(String entrada) {
        String e = entrada.toLowerCase()
                .replace("ã","a").replace("á","a").replace("â","a")
                .replace("é","e").replace("ê","e")
                .replace("í","i").replace("ó","o").replace("ô","o")
                .replace("ú","u").replace("ç","c").trim();
        if (e.contains("grande") || e.contains("sp"))      return "Grande SP";
        if (e.contains("interior"))                         return "Interior";
        if (e.contains("vale") || e.contains("litoral"))   return "Vale/Litoral";
        return entrada; // se não reconhecer, usa o que foi digitado
    }
}