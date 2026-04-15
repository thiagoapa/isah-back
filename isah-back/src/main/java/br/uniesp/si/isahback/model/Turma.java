package br.uniesp.si.isahback.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "turmas")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ex: "Terça 14h", "Quinta Manhã", "Sábado Quinzenal"
    @NotBlank(message = "O nome da turma é obrigatório")
    @Column(nullable = false, length = 100)
    private String nome;

    // SEMANAL ou QUINZENAL
    @NotNull(message = "A modalidade é obrigatória")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Modalidade modalidade;

    // Ex: "Terça", "Quarta", "Quinta", "Sábado"
    @NotBlank(message = "O dia da semana é obrigatório")
    @Column(name = "dia_semana", nullable = false, length = 20)
    private String diaSemana;

    // Ex: "14:00", "09:00", "10:00"
    @NotBlank(message = "O horário de início é obrigatório")
    @Column(name = "horario_inicio", nullable = false, length = 10)
    private String horarioInicio;

    // Ex: "16:30", "11:30", "12:30"
    @NotBlank(message = "O horário de término é obrigatório")
    @Column(name = "horario_termino", nullable = false, length = 10)
    private String horarioTermino;

    @Column(name = "valor_pix", precision = 8, scale = 2)
    private BigDecimal valorPix;

    @Column(name = "valor_cartao", precision = 8, scale = 2)
    private BigDecimal valorCartao;

    @Column(name = "vagas_totais")
    private Integer vagasTotais;

    @Column(name = "vagas_disponiveis")
    private Integer vagasDisponiveis;

    @Column(name = "ativa")
    private Boolean ativa = true;

    public enum Modalidade {
        SEMANAL, QUINZENAL
    }
}
