package br.com.brightspot.api.service;

import br.com.brightspot.api.domain.Alerta;
import br.com.brightspot.api.domain.Gadget;
import br.com.brightspot.api.dto.request.AlertaRequestDTO;
import br.com.brightspot.api.dto.response.AlertaResponseDTO;
import br.com.brightspot.api.repository.AlertaRepository;
import br.com.brightspot.api.repository.GadgetRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlertaService {

    private final AlertaRepository repository;
    private final GadgetRepository gadgetRepository;

    public Page<AlertaResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(this::convertToDTO);
    }

    public Page<AlertaResponseDTO> listarPorGadget(Long gadgetId, Pageable pageable) {
        buscarGadget(gadgetId);
        return repository.findByGadgetId(gadgetId, pageable).map(this::convertToDTO);
    }

    public AlertaResponseDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Alerta não encontrado com ID: " + id));
    }

    public AlertaResponseDTO criar(AlertaRequestDTO dto) {
        Gadget gadget = gadgetRepository.findById(dto.gadgetId())
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado para o ID: " + dto.gadgetId()));

        Alerta alerta = Alerta.builder().gadget(gadget).build();
        aplicarDados(alerta, dto, gadget);
        return convertToDTO(repository.save(alerta));
    }

    public AlertaResponseDTO atualizar(Long id, AlertaRequestDTO dto) {
        Alerta alerta = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alerta não encontrado com ID: " + id));

        Gadget gadget = gadgetRepository.findById(dto.gadgetId())
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado para o ID: " + dto.gadgetId()));

        aplicarDados(alerta, dto, gadget);
        return convertToDTO(repository.save(alerta));
    }

    public void deletar(Long id) {
        Alerta alerta = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Alerta não encontrado com ID: " + id));

        repository.delete(alerta);
    }

    private Gadget buscarGadget(Long id) {
        return gadgetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado para o ID: " + id));
    }

    private AlertaResponseDTO convertToDTO(Alerta a) {
        return new AlertaResponseDTO(
                a.getId(),
                a.getGadget().getId(),
                a.getNivelRisco(),
                a.getMensagemIa(),
                a.getAcaoSugerida(),
                a.getDataAlerta());
    }

    private void aplicarDados(Alerta alerta, AlertaRequestDTO dto, Gadget gadget) {
        alerta.setGadget(gadget);
        alerta.setNivelRisco(dto.nivelRisco());
        alerta.setMensagemIa(dto.mensagemIa());
        alerta.setAcaoSugerida(dto.acaoSugerida());
    }
}
