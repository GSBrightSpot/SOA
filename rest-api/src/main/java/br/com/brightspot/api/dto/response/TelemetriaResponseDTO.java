package br.com.brightspot.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TelemetriaResponseDTO(
                @Schema(description = "ID interno da telemetria", example = "1") Long id,
                @Schema(description = "ID do gadget relacionado", example = "1") Long gadgetId,
                @Schema(description = "Temperatura medida", example = "23.80") BigDecimal temperatura,
                @Schema(description = "Umidade medida", example = "45.20") BigDecimal umidade,
                @Schema(description = "Luminosidade medida", example = "785.40") BigDecimal luminosidade,
                @Schema(description = "Gases/qualidade do ar", example = "12.50") BigDecimal gasesQualidadeAr,
                @Schema(description = "Vibração/impacto", example = "3.20") BigDecimal vibracaoImpacto,
                @Schema(description = "Indica se a leitura veio da caixa preta", example = "0") Integer origemCaixaPreta,
                @Schema(description = "Data e hora da leitura") LocalDateTime dataLeitura

) {
}
