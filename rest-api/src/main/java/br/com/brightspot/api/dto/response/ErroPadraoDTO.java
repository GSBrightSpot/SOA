package br.com.brightspot.api.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroPadraoDTO(
        String codigo,
        String mensagem,
        Map<String, List<String>> campos,
        LocalDateTime timestamp) {
    public ErroPadraoDTO(String codigo, String mensagem) {
        this(codigo, mensagem, null, LocalDateTime.now());
    }
}