package br.com.brightspot.api.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bs_telemetria")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Telemetria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gadget_id", nullable = false)
    private Gadget gadget;

    private BigDecimal temperatura;
    private BigDecimal umidade;
    private BigDecimal luminosidade;

    @Column(name = "gases_qualidade_ar")
    private BigDecimal gasesQualidadeAr;

    @Column(name = "vibracao_impacto")
    private BigDecimal vibracaoImpacto;

    @Column(name = "origem_caixa_preta", nullable = false)
    @Builder.Default
    private Integer origemCaixaPreta = 0;

    @Column(name = "data_leitura", nullable = false, updatable = false)
    private LocalDateTime dataLeitura;

    @PrePersist
    public void prePersist() {
        if (dataLeitura == null) {
            dataLeitura = LocalDateTime.now();
        }
        if (origemCaixaPreta == null) {
            origemCaixaPreta = 0;
        }
    }
}
