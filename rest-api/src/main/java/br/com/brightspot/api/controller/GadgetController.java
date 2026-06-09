package br.com.brightspot.api.controller;

import br.com.brightspot.api.dto.request.GadgetRequestDTO;
import br.com.brightspot.api.dto.response.GadgetResponseDTO;
import br.com.brightspot.api.service.GadgetService;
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
@Tag(name = "Gadgets")
@RequestMapping("/gadgets")
@RequiredArgsConstructor
public class GadgetController {

    private final GadgetService service;

    @GetMapping
    @Operation(summary = "Lista todos os gadgets")
    public ResponseEntity<Page<GadgetResponseDTO>> listar(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(service.listarTodos(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca detalhes de um gadget por id")
    public ResponseEntity<GadgetResponseDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Registra um novo gadget")
    public ResponseEntity<GadgetResponseDTO> criar(@RequestBody @Valid GadgetRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um gadget existente")
    public ResponseEntity<GadgetResponseDTO> atualizar(@PathVariable Long id, @RequestBody @Valid GadgetRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um gadget")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}