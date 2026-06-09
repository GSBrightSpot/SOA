package br.com.brightspot.soap.service;

import java.util.List;

import br.com.brightspot.soap.model.Alerta;
import br.com.brightspot.soap.repository.AlertaRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://brightspot.com.br/ws/alertas")
public class AlertaService {

    private AlertaRepository alertaRepository = new AlertaRepository();

    @WebMethod(operationName = "ConsultarAlertas")
    public List<Alerta> consultarAlertas(
            @WebParam(name = "gadgetId") Long gadgetId) {

        System.out.println("Solicitando histórico do Gadget ID: " + gadgetId);

        return alertaRepository.buscarAlertasPorGadget(gadgetId);
    }

}