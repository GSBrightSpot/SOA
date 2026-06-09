package br.com.brightspot.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TelemetriaRequestDTO(
        @Schema(description = "ID do gadget relacionado à telemetria", example = "1")
        @NotNull(message = "O gadget é obrigatório")
        Long gadgetId,

        @Schema(description = "Temperatura medida", example = "23.80")
        BigDecimal temperatura,

        @Schema(description = "Umidade medida", example = "45.20")
        @DecimalMin(value = "0", message = "A umidade deve ser maior ou igual a 0")
        @Max(value = 100, message = "A umidade deve ser menor ou igual a 100")
        BigDecimal umidade,

        @Schema(description = "Luminosidade medida", example = "785.40")
        BigDecimal luminosidade,

        @Schema(description = "Gases/qualidade do ar", example = "12.50")
        BigDecimal gasesQualidadeAr,

        @Schema(description = "Vibração/impacto", example = "3.20")
        BigDecimal vibracaoImpacto,

        @Schema(description = "Indica se a leitura veio da caixa preta", example = "0")
        @Min(value = 0, message = "A origem da caixa preta deve ser 0 ou 1")
        @Max(value = 1, message = "A origem da caixa preta deve ser 0 ou 1")
        Integer origemCaixaPreta,

        @Schema(description = "Data e hora da leitura", example = "2026-06-03T16:53:48")
        @NotNull(message = "A data da leitura é obrigatória")
        LocalDateTime dataLeitura
) {
}
