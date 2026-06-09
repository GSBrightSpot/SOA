package br.com.brightspot.api.controller;

import br.com.brightspot.api.dto.request.AlertaRequestDTO;
import br.com.brightspot.api.dto.response.AlertaResponseDTO;
import br.com.brightspot.api.service.AlertaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Alertas")
@RequestMapping("/alertas")
@RequiredArgsConstructor
public class AlertaController {
    private final AlertaService service;

    @Operation(summary = "Lista todos os alertas")
    @GetMapping
    public ResponseEntity<Page<AlertaResponseDTO>> listar(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/gadget/{gadgetId}")
    @Operation(summary = "Lista alertas de um gadget")
    public ResponseEntity<Page<AlertaResponseDTO>> listarPorGadget(@PathVariable Long gadgetId,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.listarPorGadget(gadgetId, pageable));
    }

    @Operation(summary = "Busca detalhes de um alerta por id")
    @GetMapping("/{id}")
    public ResponseEntity<AlertaResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Operation(summary = "Cria um alerta")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Alerta criado", content = @Content),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content)
    })
    @PostMapping
    public ResponseEntity<AlertaResponseDTO> criar(@RequestBody @Valid AlertaRequestDTO request) {
        var resp = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @Operation(summary = "Atualiza um alerta existente")
    @PutMapping("/{id}")
    public ResponseEntity<AlertaResponseDTO> atualizar(@PathVariable Long id,
            @RequestBody @Valid AlertaRequestDTO request) {
        var resp = service.atualizar(id, request);
        return ResponseEntity.ok(resp);
    }

    @Operation(summary = "Remove um alerta")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
