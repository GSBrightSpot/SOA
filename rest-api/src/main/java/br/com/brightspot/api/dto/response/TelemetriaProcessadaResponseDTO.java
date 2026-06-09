package br.com.brightspot.api.dto.response;

public record TelemetriaProcessadaResponseDTO(
        TelemetriaResponseDTO dadosTelemetria,

        AnaliseIAResponseDTO analiseIA) {
}