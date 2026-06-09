package br.com.brightspot.api.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

public record AnaliseIAResponseDTO(
        @Schema(description = "Nível de risco detectado (NORMAL, ATENCAO, CRITICO)") String nivelRisco,

        @Schema(description = "Mensagem ou ação sugerida pela IA") String mensagem,

        @Schema(description = "Indica se a IA precisou registrar um alerta no banco") boolean alertaGerado) {
}