package br.com.brightspot.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public record GadgetRequestDTO(
        @Schema(description = "Número de série único do hardware", example = "BR-2026-001")
        @NotBlank(message = "O código de série é obrigatório")
        String codigoSerie,

        @Schema(description = "Nome de identificação do gadget", example = "Sonda-A1")
        @NotBlank(message = "O nome do gadget é obrigatório")
        String nome,

        @Schema(description = "Modo de operação", example = "EXPLORACAO")
        String modoOperacao,

        @Schema(description = "Status de conexão", example = "OFFLINE")
        String statusConexao,

        @Schema(description = "Percentual da bateria", example = "87.50")
        @DecimalMin(value = "0", message = "A bateria deve ser maior ou igual a 0")
        @DecimalMax(value = "100", message = "A bateria deve ser menor ou igual a 100")
        BigDecimal bateria,

        @Schema(description = "Latitude do gadget", example = "-23.5505200")
        BigDecimal latitude,

        @Schema(description = "Longitude do gadget", example = "-46.6333000")
        BigDecimal longitude
) {
}