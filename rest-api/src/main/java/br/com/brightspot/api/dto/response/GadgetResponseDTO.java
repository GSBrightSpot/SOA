package br.com.brightspot.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record GadgetResponseDTO(
        @Schema(description = "ID interno do gadget no sistema", example = "1") Long id,

        @Schema(description = "Número de série único do hardware", example = "BR-2026-001") String codigoSerie,

        @Schema(description = "Nome de identificação do gadget", example = "Sonda-A1") String nome,

        @Schema(description = "Modo de operação configurado", example = "EXPLORACAO") String modoOperacao,

        @Schema(description = "Status atual na rede", example = "ONLINE") String statusConexao,

        @Schema(description = "Percentual atual da bateria", example = "87.50") BigDecimal bateria,

        @Schema(description = "Latitude da última posição reportada", example = "-23.5505200") BigDecimal latitude,

        @Schema(description = "Longitude da última posição reportada", example = "-46.6333000") BigDecimal longitude,

        @Schema(description = "Data de criação do gadget") LocalDateTime dataCriacao) {
}