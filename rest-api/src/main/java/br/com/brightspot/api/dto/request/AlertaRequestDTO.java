package br.com.brightspot.api.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlertaRequestDTO(
        @Schema(description = "ID do gadget relacionado ao alerta", example = "1") @NotNull(message = "O gadget é obrigatório") Long gadgetId,

        @Schema(description = "Nível de risco", example = "CRITICO") @NotBlank(message = "O nível de risco é obrigatório") String nivelRisco,

        @Schema(description = "Mensagem gerada pela IA", example = "Bateria crítica detectada") @NotBlank(message = "A mensagem da IA é obrigatória") String mensagemIa,

        @Schema(description = "Ação sugerida", example = "Retornar à base") String acaoSugerida) {
}
