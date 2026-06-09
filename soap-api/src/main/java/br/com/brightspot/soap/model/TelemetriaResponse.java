package br.com.brightspot.soap.model;

public class TelemetriaResponse {
    private String nivelRisco;
    private String mensagemIa;

    public TelemetriaResponse() {
    }

    public TelemetriaResponse(String nivelRisco, String mensagemIa) {
        this.nivelRisco = nivelRisco;
        this.mensagemIa = mensagemIa;
    }

    public String getNivelRisco() {
        return nivelRisco;
    }

    public void setNivelRisco(String nivelRisco) {
        this.nivelRisco = nivelRisco;
    }

    public String getMensagemIa() {
        return mensagemIa;
    }

    public void setMensagemIa(String mensagemIa) {
        this.mensagemIa = mensagemIa;
    }
}