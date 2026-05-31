package br.com.utopia.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

// ============================================================
// 🌐 UTOPIA — IbgeApiService
// 📦 Consome a API pública do IBGE para dados municipais
// 🎓 Conceitos: HttpClient (Java 11+), API REST, JSON parsing
// 🔗 API: https://servicodados.ibge.gov.br/api/v1/localidades
// ============================================================

public class IbgeApiService {

    // 🔗 URL base da API do IBGE — 100% gratuita e pública
    private static final String BASE_URL =
        "https://servicodados.ibge.gov.br/api/v1/localidades";

    // 🌐 Cliente HTTP reutilizável
    private final HttpClient httpClient = HttpClient.newHttpClient();

    // ============================================================
    // 🔍 MÉTODO: Buscar municípios do estado de SP
    // 📊 Retorna JSON com todos os municípios paulistas
    // ============================================================
    public String buscarMunicipiosSP() {
        // 🗺️ Código IBGE do estado de São Paulo = 35
        String url = BASE_URL + "/estados/35/municipios";

        System.out.println("🌐 Consultando IBGE API...");
        System.out.println("📡 URL: " + url);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .header("Accept", "application/json")
                .build();

            HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                System.out.println("✅ IBGE API respondeu com sucesso!");
                System.out.println("📦 Dados recebidos: " +
                    response.body().length() + " caracteres");
                return response.body();
            } else {
                System.err.println("⚠️ Status HTTP: " + response.statusCode());
                return null;
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Erro ao consultar IBGE: " + e.getMessage());
            return null;
        }
    }

    // ============================================================
    // 🔍 MÉTODO: Buscar dados de um município específico pelo código
    // 📊 Ex: código de São Paulo = 3550308
    // ============================================================
    public String buscarMunicipioPorCodigo(String codigoIbge) {
        String url = BASE_URL + "/municipios/" + codigoIbge;

        System.out.println("🔍 Buscando município código IBGE: " + codigoIbge);

        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .header("Accept", "application/json")
                .build();

            HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                System.out.println("✅ Dados recebidos do IBGE!");
                return response.body();
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("❌ Erro IBGE: " + e.getMessage());
        }
        return null;
    }

    // ============================================================
    // 🌡️ MÉTODO: Simular dados satelitais (NASA FIRMS / Sentinel)
    // 📡 Em produção: integrar com NASA FIRMS API Key
    // ============================================================
    public String simularDadosSatelitais(String municipio) {
        System.out.println("🛰️ Simulando coleta de dados satelitais para: " + municipio);
        System.out.println("   → NASA FIRMS: focos de calor verificados");
        System.out.println("   → Sentinel-1: análise SAR de inundações");
        System.out.println("   → Sentinel-2: NDVI calculado");

        // 📊 Retorna JSON simulado com dados satelitais
        return """
            {
              "municipio": "%s",
              "fonte": "NASA_FIRMS + ESA_COPERNICUS",
              "timestamp": "%s",
              "focosCalor": 2,
              "ndvi": 0.12,
              "riscoChuva": "MODERADO",
              "alertaEnchente": false
            }
            """.formatted(municipio, java.time.LocalDateTime.now());
    }
}
