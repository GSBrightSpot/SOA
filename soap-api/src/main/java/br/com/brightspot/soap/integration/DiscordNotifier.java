package br.com.brightspot.soap.integration;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;

public class DiscordNotifier {

    private static final String WEBHOOK_URL = System.getenv("DISCORD_WEBHOOK_URL");

    public static void enviarAlerta(Long gadgetId, double temperatura, double umidade, double luminosidade,
            double gases, double vibracao, int origemCaixaPreta, String nivelRisco) {

        if (WEBHOOK_URL == null || WEBHOOK_URL.isBlank()) {
            System.err.println("Aviso: DISCORD_WEBHOOK_URL não configurada.");
            return;
        }

        int corEmbed;
        String tituloTexto;
        String descricao;

        if ("CRITICO".equalsIgnoreCase(nivelRisco)) {
            corEmbed = 16711680;
            tituloTexto = "ALERTA CRÍTICO";
            descricao = "Evacuação imediata recomendada! Os sensores registraram parâmetros ambientais em níveis letais.";
        } else {
            corEmbed = 16766720;
            tituloTexto = "ALERTA DE ATENÇÃO";
            descricao = "Aviso preventivo. Anomalias operacionais detectadas que exigem verificação da equipe.";
        }

        String timestampIso = Instant.now().toString().replace("T", " ").substring(0, 19);
        String origemDescricao = (origemCaixaPreta == 1) ? "Lote/Offline" : "Tempo Real";

        String jsonPayload = """
                {
                  "embeds": [{
                    "author": {
                      "name": "Monitoramento do Gadget #%d"
                    },
                    "title": "BrightSpot - %s",
                    "description": "%s\\n\\n**Leituras Atuais do Ambiente:**",
                    "color": %d,
                    "fields": [
                      {"name": "🌡️ Temperatura", "value": "**%.1f °C**", "inline": true},
                      {"name": "💧 Umidade", "value": "**%.1f %%**", "inline": true},
                      {"name": "💨 Gases", "value": "**%.1f**", "inline": true},

                      {"name": "💥 Vibração", "value": "**%.1f**", "inline": true},
                      {"name": "💡 Luminosidade", "value": "**%.1f lx**", "inline": true},
                      {"name": "🗃️ Origem", "value": "**%s**", "inline": true},
                      {"name": "", "value": "", "inline": false}
                    ],
                    "footer": {
                      "text": "BrightSpot IoT System • %s"
                    }
                  }]
                }
                """
                .formatted(
                        gadgetId,
                        tituloTexto,
                        descricao,
                        corEmbed,
                        temperatura, umidade, gases,
                        vibracao, luminosidade, origemDescricao,
                        timestampIso);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(WEBHOOK_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                System.out.println("Notificação de " + nivelRisco + " enviada ao Discord!");
            } else {
                System.err.println("Falha no envio para o Discord. Status: " + response.statusCode());
            }

        } catch (Exception e) {
            System.err.println("Erro ao comunicar com a API do Discord: " + e.getMessage());
        }
    }
}