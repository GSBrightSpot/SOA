package br.com.brightspot.api.controller;

import br.com.brightspot.api.dto.request.TelemetriaRequestDTO;
import br.com.brightspot.api.dto.response.TelemetriaProcessadaResponseDTO;
import br.com.brightspot.api.dto.response.TelemetriaResponseDTO;
import br.com.brightspot.api.service.TelemetriaService;
import io.swagger.v3.oas.annotations.Operation;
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
@Tag(name = "Telemetria")
@RequestMapping("/telemetrias")
@RequiredArgsConstructor
public class TelemetriaController {

    private final TelemetriaService service;

    @GetMapping
    @Operation(summary = "Lista todas as telemetrias")
    public ResponseEntity<Page<TelemetriaResponseDTO>> listar(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/gadget/{gadgetId}")
    @Operation(summary = "Lista telemetrias de um gadget")
    public ResponseEntity<Page<TelemetriaResponseDTO>> listarPorGadget(@PathVariable Long gadgetId,
            @ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.listarPorGadget(gadgetId, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca detalhes de uma telemetria por id")
    public ResponseEntity<TelemetriaResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Registra uma nova telemetria e processa o risco via IA")
    public ResponseEntity<TelemetriaProcessadaResponseDTO> criar(@RequestBody @Valid TelemetriaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma telemetria existente")
    public ResponseEntity<TelemetriaResponseDTO> atualizar(@PathVariable Long id,
            @RequestBody @Valid TelemetriaRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma telemetria")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
