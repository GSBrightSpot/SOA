package br.com.brightspot.api.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bs_alertas")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Alerta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gadget_id", nullable = false)
    private Gadget gadget;
    
    @Column(name = "nivel_risco", nullable = false)
    private String nivelRisco;

    @Column(name = "mensagem_ia", nullable = false)
    private String mensagemIa;
    
    @Column(name = "acao_sugerida")
    private String acaoSugerida;

    @Column(name = "data_alerta", updatable = false)
    private LocalDateTime dataAlerta;
    
    @PrePersist
    public void prePersist() {
        if (dataAlerta == null) {
            dataAlerta = LocalDateTime.now();
        }
    }
}
