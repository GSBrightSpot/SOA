package br.com.brightspot.api.service;

import br.com.brightspot.api.domain.Gadget;
import br.com.brightspot.api.domain.Telemetria;
import br.com.brightspot.api.dto.request.AlertaRequestDTO;
import br.com.brightspot.api.dto.request.TelemetriaRequestDTO;
import br.com.brightspot.api.dto.response.AnaliseIAResponseDTO;
import br.com.brightspot.api.dto.response.TelemetriaProcessadaResponseDTO;
import br.com.brightspot.api.dto.response.TelemetriaResponseDTO;
import br.com.brightspot.api.repository.GadgetRepository;
import br.com.brightspot.api.repository.TelemetriaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class TelemetriaService {

    private static final Pattern NIVEL_RISCO_PATTERN = Pattern.compile("<nivelRisco>\\s*(.*?)\\s*</nivelRisco>",
            Pattern.DOTALL);
    private static final Pattern MENSAGEM_IA_PATTERN = Pattern.compile("<mensagemIa>\\s*(.*?)\\s*</mensagemIa>",
            Pattern.DOTALL);

    private final TelemetriaRepository repository;
    private final GadgetRepository gadgetRepository;
    private final SoapIntegrationService soapIntegrationService;
    private final AlertaService alertaService;

    public Page<TelemetriaResponseDTO> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(this::convertToDTO);
    }

    public Page<TelemetriaResponseDTO> listarPorGadget(Long gadgetId, Pageable pageable) {
        buscarGadget(gadgetId);
        return repository.findByGadgetId(gadgetId, pageable).map(this::convertToDTO);
    }

    public TelemetriaResponseDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(this::convertToDTO)
                .orElseThrow(() -> new EntityNotFoundException("Telemetria não encontrada com ID: " + id));
    }

    @Transactional
    public TelemetriaProcessadaResponseDTO criar(TelemetriaRequestDTO dto) {
        Gadget gadget = buscarGadget(dto.gadgetId());

        Telemetria telemetria = new Telemetria();
        aplicarDados(telemetria, dto, gadget);
        telemetria = repository.save(telemetria);

        String respostaXmlSoap = soapIntegrationService.enviarTelemetriaParaIA(
                telemetria.getGadget().getId(),
                valorOuZero(telemetria.getTemperatura()),
                valorOuZero(telemetria.getUmidade()),
                valorOuZero(telemetria.getLuminosidade()),
                valorOuZero(telemetria.getGasesQualidadeAr()),
                valorOuZero(telemetria.getVibracaoImpacto()),
                telemetria.getOrigemCaixaPreta() != null ? telemetria.getOrigemCaixaPreta() : 0);

        String nivelRisco;
        String mensagemIA;

        if (respostaXmlSoap == null || respostaXmlSoap.isBlank()) {
            nivelRisco = "INDISPONIVEL";
            mensagemIA = "Análise de risco suspensa: Sistema de IA temporariamente offline.";
        } else {
            nivelRisco = extrairTag(respostaXmlSoap, NIVEL_RISCO_PATTERN, "NORMAL").toUpperCase();
            mensagemIA = extrairTag(respostaXmlSoap, MENSAGEM_IA_PATTERN, "Análise concluída com sucesso.");
        }

        boolean alertaGerado = "CRITICO".equals(nivelRisco) || "ATENCAO".equals(nivelRisco);

        if (alertaGerado) {
            AlertaRequestDTO alertaRequest = new AlertaRequestDTO(
                    telemetria.getGadget().getId(),
                    nivelRisco,
                    mensagemIA,
                    null);
            alertaService.criar(alertaRequest);
        }

        TelemetriaResponseDTO telemetriaBaseDTO = convertToDTO(telemetria);

        AnaliseIAResponseDTO analiseDTO = new AnaliseIAResponseDTO(
                nivelRisco,
                mensagemIA,
                alertaGerado);

        return new TelemetriaProcessadaResponseDTO(telemetriaBaseDTO, analiseDTO);
    }

    public TelemetriaResponseDTO atualizar(Long id, TelemetriaRequestDTO dto) {
        Telemetria telemetria = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Telemetria não encontrada com ID: " + id));

        Gadget gadget = buscarGadget(dto.gadgetId());
        aplicarDados(telemetria, dto, gadget);
        return convertToDTO(repository.save(telemetria));
    }

    public void deletar(Long id) {
        Telemetria telemetria = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Telemetria não encontrada com ID: " + id));
        repository.delete(telemetria);
    }

    private Gadget buscarGadget(Long id) {
        return gadgetRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Gadget não encontrado para o ID: " + id));
    }

    private TelemetriaResponseDTO convertToDTO(Telemetria t) {
        return new TelemetriaResponseDTO(
                t.getId(),
                t.getGadget().getId(),
                t.getTemperatura(),
                t.getUmidade(),
                t.getLuminosidade(),
                t.getGasesQualidadeAr(),
                t.getVibracaoImpacto(),
                t.getOrigemCaixaPreta(),
                t.getDataLeitura());
    }

    private void aplicarDados(Telemetria telemetria, TelemetriaRequestDTO dto, Gadget gadget) {
        telemetria.setGadget(gadget);
        telemetria.setTemperatura(dto.temperatura());
        telemetria.setUmidade(dto.umidade());
        telemetria.setLuminosidade(dto.luminosidade());
        telemetria.setGasesQualidadeAr(dto.gasesQualidadeAr());
        telemetria.setVibracaoImpacto(dto.vibracaoImpacto());
        telemetria.setOrigemCaixaPreta(dto.origemCaixaPreta() != null ? dto.origemCaixaPreta() : 0);
        telemetria.setDataLeitura(dto.dataLeitura());
    }

    private double valorOuZero(BigDecimal valor) {
        return valor != null ? valor.doubleValue() : 0d;
    }

    private String extrairTag(String xml, Pattern pattern, String valorPadrao) {
        if (xml == null || xml.isBlank()) {
            return valorPadrao;
        }

        Matcher matcher = pattern.matcher(xml);
        if (!matcher.find()) {
            return valorPadrao;
        }

        String valor = matcher.group(1);
        return (valor == null || valor.isBlank()) ? valorPadrao : valor.trim();
    }
}