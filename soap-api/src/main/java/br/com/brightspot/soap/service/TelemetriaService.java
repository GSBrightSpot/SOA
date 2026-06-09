package br.com.brightspot.soap.service;

import br.com.brightspot.soap.integration.DiscordNotifier;
import br.com.brightspot.soap.model.TelemetriaResponse;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://brightspot.com.br/ws/telemetria")
public class TelemetriaService {

    @WebMethod(operationName = "ProcessarTelemetria")
    public TelemetriaResponse processar(
            @WebParam(name = "gadgetId") Long gadgetId,
            @WebParam(name = "temperatura") double temperatura,
            @WebParam(name = "umidade") double umidade,
            @WebParam(name = "luminosidade") double luminosidade,
            @WebParam(name = "gases") double gases,
            @WebParam(name = "vibracao") double vibracao,
            @WebParam(name = "origemCaixaPreta") int origemCaixaPreta) {

        System.out.println("\n--------------------------------------------------");
        System.out.println("Processando telemetria do Gadget ID: " + gadgetId);
        System.out.printf("Temp: %.1f°C | Umid: %.1f%% | Gases: %.1f%n", temperatura, umidade, gases);
        System.out.printf("Vibração: %.1f | Lum: %.1f | Caixa Preta: %d%n", vibracao, luminosidade,
                origemCaixaPreta);
        System.out.println("--------------------------------------------------\n");

        if (gases > 15.0 || temperatura > 45.0 || vibracao > 8.0) {
            DiscordNotifier.enviarAlerta(gadgetId, temperatura, umidade, luminosidade, gases, vibracao,
                    origemCaixaPreta, "CRITICO");
            return new TelemetriaResponse("CRITICO", "Risco iminente. Parâmetros ambientais em níveis letais.");
        }

        if (gases > 8.0 || temperatura > 35.0 || vibracao > 4.0 || umidade < 20.0 || umidade > 85.0) {
            DiscordNotifier.enviarAlerta(gadgetId, temperatura, umidade, luminosidade, gases, vibracao,
                    origemCaixaPreta, "ATENCAO");
            return new TelemetriaResponse("ATENCAO", "Alerta preventivo. Sensores detectaram anomalias operacionais.");
        }
        if (origemCaixaPreta == 1) {
            return new TelemetriaResponse("NORMAL", "Ambiente seguro. (Dados recuperados do armazenamento offline).");
        }

        return new TelemetriaResponse("NORMAL", "Ambiente seguro. Todos os sensores operam dentro da normalidade.");
    }
}