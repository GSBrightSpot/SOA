package br.com.brightspot.api.exception;

import br.com.brightspot.api.dto.response.ErroPadraoDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErroPadraoDTO> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        ErroPadraoDTO erro = new ErroPadraoDTO("USUARIO_JA_EXISTE", ex.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroPadraoDTO> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, List<String>> fields = new LinkedHashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fields.computeIfAbsent(error.getField(), k -> new ArrayList<>())
                    .add(error.getDefaultMessage());
        }

        ErroPadraoDTO erro = new ErroPadraoDTO("VALIDACAO_FALHOU", "Os dados enviados são inválidos", fields,
                LocalDateTime.now());
        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroPadraoDTO> handleDataIntegrity(DataIntegrityViolationException ex) {
        String causaRaiz = ex.getMostSpecificCause().getMessage();
        String mensagemTratada = "Não foi possível processar a requisição devido a um conflito nos dados informados.";

        if (causaRaiz != null) {
            if (causaRaiz.contains("UK_GADGETS_SERIE")) {
                mensagemTratada = "Já existe um Gadget cadastrado com este número de série.";
            } else if (causaRaiz.contains("CHK_GADGETS_MODO")) {
                mensagemTratada = "O modo de operação deve ser um dos valores válidos: EXPLORACAO, ECONOMIA, CAIXA_PRETA ou ALERTA.";
            } else if (causaRaiz.contains("CHK_GADGETS_STATUS")) {
                mensagemTratada = "O status de conexão deve ser um dos valores válidos: ONLINE, OFFLINE ou ERRO.";
            } else if (causaRaiz.contains("CHK_GADGETS_BATERIA")) {
                mensagemTratada = "O nível de bateria deve estar entre 0 e 100%.";
            } else if (causaRaiz.contains("CHK_TELEM_UMIDADE")) {
                mensagemTratada = "O nível de umidade deve estar entre 0 e 100%.";
            } else if (causaRaiz.contains("CHK_TELEM_CAIXA_PRETA")) {
                mensagemTratada = "O campo de origem da caixa preta deve ser 0 ou 1.";
            } else if (causaRaiz.contains("CHK_ALERTAS_RISCO")) {
                mensagemTratada = "O nível de risco deve ser um dos valores válidos: NORMAL, ATENCAO ou CRITICO.";
            } else if (causaRaiz.contains("ORA-00001")) {
                mensagemTratada = "Conflito de dados: um registro único já existe no sistema.";
            } else if (causaRaiz.contains("ORA-02292")) {
                mensagemTratada = "Este registro não pode ser excluído pois está sendo utilizado por outras partes do sistema.";
            }
        }

        ErroPadraoDTO erro = new ErroPadraoDTO("CONFLITO_DE_DADOS", mensagemTratada);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(erro);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ErroPadraoDTO> handleEntityNotFound(EntityNotFoundException ex) {
        ErroPadraoDTO erro = new ErroPadraoDTO("RECURSO_NAO_ENCONTRADO", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErroPadraoDTO> handleAuthentication(AuthenticationException ex) {
        ErroPadraoDTO erro = new ErroPadraoDTO("NAO_AUTENTICADO", "Usuário não autenticado ou token inválido");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(erro);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErroPadraoDTO> handleAccessDenied(AccessDeniedException ex) {
        ErroPadraoDTO erro = new ErroPadraoDTO("ACESSO_NEGADO", "Você não tem permissão para acessar este recurso");
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(erro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroPadraoDTO> handleGenericException(Exception ex) {
        ex.printStackTrace();
        ErroPadraoDTO erro = new ErroPadraoDTO("ERRO_INTERNO_SERVIDOR",
                "Ocorreu um erro interno inesperado no servidor");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroPadraoDTO> handleIllegalArgument(IllegalArgumentException ex) {
        ErroPadraoDTO erro = new ErroPadraoDTO("ARGUMENTO_INVALIDO", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}