package br.uniesp.si.isahback.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "oficinas")
public class Oficina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ex: "Cerâmica ao Vinho", "Kit Café da Manhã", "Kit Café da Tarde", "Aula Avulsa"
    @NotBlank(message = "O nome da oficina é obrigatório")
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @NotNull(message = "O tipo é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TipoOficina tipo;

    @Column(name = "valor_pix", precision = 8, scale = 2)
    private BigDecimal valorPix;

    @Column(name = "data_realizacao")
    private LocalDate dataRealizacao;

    @Column(name = "horario_inicio")
    private LocalTime horarioInicio;

    @Column(name = "horario_termino")
    private LocalTime horarioTermino;

    @Column(name = "vagas_totais")
    private Integer vagasTotais;

    @Column(name = "vagas_disponiveis")
    private Integer vagasDisponiveis;

    // Peças ficam prontas em até 40-50 dias
    @Column(name = "prazo_retirada_dias")
    private Integer prazoRetiradaDias = 45;

    @Column(name = "ativa")
    private Boolean ativa = true;

    public enum TipoOficina {
        CERAMICA_AO_VINHO,
        KIT_CAFE_MANHA,
        KIT_CAFE_TARDE,
        AULA_AVULSA,
        EVENTO_PRIVADO
    }
}
