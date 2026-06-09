package br.com.brightspot.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

public record AlertaResponseDTO(
                @Schema(description = "ID do alerta", example = "1") Long id,
                @Schema(description = "ID do gadget relacionado", example = "1") Long gadgetId,
                @Schema(description = "Nível de risco", example = "CRITICO") String nivelRisco,
                @Schema(description = "Mensagem gerada pela IA", example = "Bateria crítica detectada") String mensagemIa,
                @Schema(description = "Ação sugerida", example = "Retornar à base") String acaoSugerida,
                @Schema(description = "Data de criação do alerta") LocalDateTime dataAlerta) {
}
