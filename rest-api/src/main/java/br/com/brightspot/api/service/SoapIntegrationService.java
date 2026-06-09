package br.com.brightspot.api.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SoapIntegrationService {

   public String enviarTelemetriaParaIA(Long gadgetId, double temp, double umidade, double luminosidade, double gases,
         double vibracao, int origemCaixaPreta) {

      RestTemplate restTemplate = new RestTemplate();
      String soapEndpointUrl = "http://localhost:8081/ws/telemetria";

      String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:tel="http://brightspot.com.br/ws/telemetria">
               <soapenv:Header/>
               <soapenv:Body>
                  <tel:ProcessarTelemetria>
                     <gadgetId>%d</gadgetId>
                     <temperatura>%s</temperatura>
                     <umidade>%s</umidade>
                     <luminosidade>%s</luminosidade>
                     <gases>%s</gases>
                     <vibracao>%s</vibracao>
                     <origemCaixaPreta>%d</origemCaixaPreta>
                  </tel:ProcessarTelemetria>
               </soapenv:Body>
            </soapenv:Envelope>
            """
            .formatted(gadgetId, temp, umidade, luminosidade, gases, vibracao, origemCaixaPreta);

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.TEXT_XML);

      HttpEntity<String> request = new HttpEntity<>(soapRequest, headers);

      try {
         ResponseEntity<String> response = restTemplate.postForEntity(soapEndpointUrl, request, String.class);
         return response.getBody();
      } catch (Exception ex) {
         return null;
      }
   }
}