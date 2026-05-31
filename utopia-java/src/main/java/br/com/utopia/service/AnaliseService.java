package br.com.utopia.service;

import br.com.utopia.model.Municipio;
import br.com.utopia.model.Recomendacao;
import br.com.utopia.model.Recomendacao.Prioridade;

import java.util.ArrayList;
import java.util.List;

// ============================================================
// ⚙️ UTOPIA — AnaliseService
// 📦 Lógica de negócio: cálculo de score e recomendações
// 🎓 Conceitos: Service Layer, métodos estáticos, lógica OOP
// ============================================================

public class AnaliseService {

    // ============================================================
    // 📊 MÉTODO: Calcular Índice Utopia
    // 🧮 Fórmula: média ponderada dos indicadores
    // ============================================================
    public static int calcularIndiceUtopia(Municipio m) {
        /*
         * 🧮 FÓRMULA DO ÍNDICE UTOPIA
         * ─────────────────────────────────────────────────────
         * Cada indicador tem um peso diferente baseado no impacto
         * na qualidade de vida urbana:
         *
         *  Infraestrutura  → 25% (mobilidade e serviços básicos)
         *  Saúde Pública   → 25% (bem-estar da população)
         *  Educação        → 20% (desenvolvimento humano)
         *  Área Verde      → 15% (qualidade ambiental)
         *  Risco Enchentes → 15% (segurança — quanto MENOR, melhor)
         * ─────────────────────────────────────────────────────
         */
        double score =
            (m.getInfraestrutura()  * 0.25) +
            (m.getSaudePublica()    * 0.25) +
            (m.getEducacao()        * 0.20) +
            (m.getCoberturaVerde()  * 0.15) +
            // ⚠️ Risco: invertido — quanto menor o risco, melhor o score
            ((100 - m.getRiscoEnchentes()) * 0.15);

        int resultado = (int) Math.round(score);
        System.out.println("📊 Índice Utopia calculado para " +
            m.getNome() + ": " + resultado + " pts");
        return resultado;
    }

    // ============================================================
    // 🏗️ MÉTODO: Gerar recomendações automáticas
    // 📋 Analisa os indicadores e sugere intervenções prioritárias
    // ============================================================
    public static List<Recomendacao> gerarRecomendacoes(Municipio m) {
        List<Recomendacao> lista = new ArrayList<>();
        int id = 1; // 🔢 ID temporário — banco vai gerar com sequence

        System.out.println("\n🏗️ Gerando recomendações para: " + m.getNome());

        // 🌊 ENCHENTES — Risco acima de 60% = CRÍTICO
        if (m.getRiscoEnchentes() > 60) {
            lista.add(new Recomendacao(id++, m.getId(),
                "DRENAGEM",
                "Sistema de macro drenagem e contenção de enchentes",
                Prioridade.CRITICA,
                "R$ " + (m.getRiscoEnchentes() * 5) + "M",
                "20-30 meses",
                7.0
            ));
            System.out.println("   ⚠️ Risco enchentes crítico → Drenagem prioritária");
        }

        // 🌿 ÁREA VERDE — Abaixo de 10% = CRÍTICO
        if (m.getCoberturaVerde() < 10) {
            lista.add(new Recomendacao(id++, m.getId(),
                "PARQUE",
                "Parques lineares e arborização de vias urbanas",
                Prioridade.CRITICA,
                "R$ " + ((12 - m.getCoberturaVerde()) * 9) + "M",
                "12 meses",
                3.0
            ));
            System.out.println("   🌿 Área verde crítica → Parques prioritários");
        }

        // 🏥 SAÚDE — Abaixo de 55% = URGENTE
        if (m.getSaudePublica() < 55) {
            lista.add(new Recomendacao(id++, m.getId(),
                "HOSPITAL",
                "Novas unidades de saúde (UPA / Hospital Municipal)",
                Prioridade.URGENTE,
                "R$ " + ((65 - m.getSaudePublica()) * 4) + "M",
                "36 meses",
                6.0
            ));
            System.out.println("   🏥 Saúde deficiente → Hospital urgente");
        }

        // 🏗️ INFRAESTRUTURA — Abaixo de 65% = URGENTE
        if (m.getInfraestrutura() < 65) {
            lista.add(new Recomendacao(id++, m.getId(),
                "ESTRADA",
                "Ampliação e modernização da malha viária",
                Prioridade.URGENTE,
                "R$ " + ((70 - m.getInfraestrutura()) * 6) + "M",
                "24 meses",
                4.0
            ));
            System.out.println("   🏗️ Infraestrutura fraca → Estradas urgentes");
        }

        // 🎓 EDUCAÇÃO — Abaixo de 60% = URGENTE
        if (m.getEducacao() < 60) {
            lista.add(new Recomendacao(id++, m.getId(),
                "ESCOLA",
                "Construção de escolas municipais e técnicas",
                Prioridade.URGENTE,
                "R$ " + ((65 - m.getEducacao()) * 3) + "M",
                "18 meses",
                5.0
            ));
            System.out.println("   🎓 Educação deficiente → Escolas urgentes");
        }

        // 🛰️ MONITORAMENTO — Sempre estratégico
        lista.add(new Recomendacao(id, m.getId(),
            "SATELITE",
            "Monitoramento contínuo via NASA FIRMS e ESA Copernicus",
            Prioridade.ESTRATEGICA,
            "R$ 30M",
            "12 meses",
            2.0
        ));

        System.out.println("✅ Total de recomendações geradas: " + lista.size());
        return lista;
    }

    // ============================================================
    // 📈 MÉTODO: Projeção do score para 2030
    // ============================================================
    public static void exibirProjecao2030(Municipio m) {
        int scoreAtual = m.getScoreUtopia();
        int scoreSemInterv = Math.max(20, scoreAtual - 8);
        int scoreComInterv = Math.min(95, scoreAtual + 18);

        System.out.println("\n📈 ═══ PROJEÇÃO 2030 — " + m.getNome() + " ═══");
        System.out.println("   📊 Score atual        : " + scoreAtual + " pts");
        System.out.println("   📉 Sem intervenção    : " + scoreSemInterv + " pts (-" + (scoreAtual - scoreSemInterv) + ")");
        System.out.println("   📈 Com intervenções   : " + scoreComInterv + " pts (+" + (scoreComInterv - scoreAtual) + ")");
        System.out.println("   💰 ROI estimado       : R$ 4,2 retornados por cada R$ 1 investido");
        System.out.println("   🌡️  Temperatura 2050   : +" + "1.8°C a +2.4°C (IPCC AR6)");
    }
}
