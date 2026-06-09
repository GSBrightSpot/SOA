package br.com.brightspot.soap.model;

public class Alerta {
    private Long id;
    private Long gadgetId;
    private String nivelRisco;
    private String mensagemIa;
    private String acaoSugerida;
    private String dataAlerta;

    public Alerta() {
    }

    public Alerta(Long id, Long gadgetId, String nivelRisco, String mensagemIa, String acaoSugerida,
            String dataAlerta) {
        this.id = id;
        this.gadgetId = gadgetId;
        this.nivelRisco = nivelRisco;
        this.mensagemIa = mensagemIa;
        this.acaoSugerida = acaoSugerida;
        this.dataAlerta = dataAlerta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGadgetId() {
        return gadgetId;
    }

    public void setGadgetId(Long gadgetId) {
        this.gadgetId = gadgetId;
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

    public String getAcaoSugerida() {
        return acaoSugerida;
    }

    public void setAcaoSugerida(String acaoSugerida) {
        this.acaoSugerida = acaoSugerida;
    }

    public String getDataAlerta() {
        return dataAlerta;
    }

    public void setDataAlerta(String dataAlerta) {
        this.dataAlerta = dataAlerta;
    }
}