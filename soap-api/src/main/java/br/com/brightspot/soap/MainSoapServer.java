package br.com.brightspot.soap;

import br.com.brightspot.soap.service.AlertaService;
import br.com.brightspot.soap.service.TelemetriaService;
import jakarta.xml.ws.Endpoint;

public class MainSoapServer {
    public static void main(String[] args) {
        String porta = "8081";

        String urlTelemetria = "http://localhost:" + porta + "/ws/telemetria";
        String urlAlertas = "http://localhost:" + porta + "/ws/alertas";

        System.out.println("Iniciando servidor SOAP JAX-WS...");

        Endpoint.publish(urlTelemetria, new TelemetriaService());
        Endpoint.publish(urlAlertas, new AlertaService());

        System.out.println("Servidor rodando com sucesso!");
        System.out.println("-------------------------------------------------");
        System.out.println("-> WSDL de Telemetria (Processamento IA): \n" + urlTelemetria + "?wsdl\n");
        System.out.println("-> WSDL de Alertas (Consultas Oracle):    \n" + urlAlertas + "?wsdl");
        System.out.println("-------------------------------------------------");
    }
}