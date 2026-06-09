package br.com.brightspot.api.domain;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bs_gadgets")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gadget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_serie", unique = true, nullable = false)
    private String codigoSerie;

    @Column(nullable = false)
    private String nome;

    @Column(name = "modo_operacao", nullable = false)
    @Builder.Default
    private String modoOperacao = "EXPLORACAO";

    @Column(name = "status_conexao", nullable = false)
    @Builder.Default
    private String statusConexao = "OFFLINE";

    private BigDecimal bateria;

    private BigDecimal latitude;

    private BigDecimal longitude;

    @Column(name = "data_criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @PrePersist
    public void prePersist() {
        if (dataCriacao == null) {
            dataCriacao = LocalDateTime.now();
        }
        if (modoOperacao == null) {
            modoOperacao = "EXPLORACAO";
        }
        if (statusConexao == null) {
            statusConexao = "OFFLINE";
        }
    }
}
