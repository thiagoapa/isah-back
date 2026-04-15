package br.uniesp.si.isahback.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inscricoes_oficina")
public class InscricaoOficina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A oficina é obrigatória")
    @ManyToOne
    @JoinColumn(name = "oficina_id", nullable = false)
    private Oficina oficina;

    // Participante pode ser um aluno já cadastrado ou um convidado avulso
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    // Para participantes que não são alunos regulares
    @Column(name = "nome_participante", length = 100)
    private String nomeParticipante;

    @Column(name = "telefone_participante", length = 20)
    private String telefoneParticipante;

    @Column(name = "data_inscricao", nullable = false)
    private LocalDate dataInscricao = LocalDate.now();

    // CONFIRMADA, CANCELADA, LISTA_ESPERA
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusInscricao status = StatusInscricao.CONFIRMADA;

    @Column(name = "pagamento_confirmado")
    private Boolean pagamentoConfirmado = false;

    // Data em que as peças ficam disponíveis para retirada
    @Column(name = "data_retirada_prevista")
    private LocalDate dataRetiradaPrevista;

    @Column(name = "pecas_retiradas")
    private Boolean pecasRetiradas = false;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    public enum StatusInscricao {
        CONFIRMADA, CANCELADA, LISTA_ESPERA
    }
}
