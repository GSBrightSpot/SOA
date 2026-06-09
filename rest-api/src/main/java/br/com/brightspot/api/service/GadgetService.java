package br.com.brightspot.api.service;

import br.com.brightspot.api.domain.Gadget;
import br.com.brightspot.api.dto.request.GadgetRequestDTO;
import br.com.brightspot.api.dto.response.GadgetResponseDTO;
import br.com.brightspot.api.repository.GadgetRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GadgetService {

    private final GadgetRepository repository;

    public Page<GadgetResponseDTO> listarTodos(Pageable pageable) {

        return repository.findAll(pageable).map(this::convertToDTO);
    }

    public GadgetResponseDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado com ID: " + id));
    }

    public GadgetResponseDTO criar(GadgetRequestDTO dto) {
        Gadget gadget = new Gadget();
        aplicarDados(gadget, dto);
        return convertToDTO(repository.save(gadget));
    }

    public GadgetResponseDTO atualizar(Long id, GadgetRequestDTO dto) {
        Gadget gadget = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado com ID: " + id));

        aplicarDados(gadget, dto);
        return convertToDTO(repository.save(gadget));
    }

    public void deletar(Long id) {
        Gadget gadget = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado com ID: " + id));

        repository.delete(gadget);
    }

    private GadgetResponseDTO convertToDTO(Gadget g) {
        return new GadgetResponseDTO(
                g.getId(),
                g.getCodigoSerie(),
                g.getNome(),
                g.getModoOperacao(),
                g.getStatusConexao(),
                g.getBateria(),
                g.getLatitude(),
                g.getLongitude(),
                g.getDataCriacao());
    }

    private void aplicarDados(Gadget gadget, GadgetRequestDTO dto) {
        gadget.setCodigoSerie(dto.codigoSerie());
        gadget.setNome(dto.nome());
        gadget.setModoOperacao(dto.modoOperacao() != null ? dto.modoOperacao() : "EXPLORACAO");
        gadget.setStatusConexao(dto.statusConexao() != null ? dto.statusConexao() : "OFFLINE");
        gadget.setBateria(dto.bateria());
        gadget.setLatitude(dto.latitude());
        gadget.setLongitude(dto.longitude());
    }
}