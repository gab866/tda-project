package br.edu.ifsul.cstsi.tda_gabriel_project.lance;

import br.edu.ifsul.cstsi.tda_gabriel_project.participante.Participante;
import br.edu.ifsul.cstsi.tda_gabriel_project.item_leilao.ItemLeilao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "lances")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Lance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "valor_lance")
    private double valor;

    @Column(name = "data_hora_lance")
    private LocalTime hora;

    @ManyToOne
    @JoinColumn(name = "participante_id")
    private Participante participante;

    @ManyToOne
    @JoinColumn(name = "item_leilao_id")
    private ItemLeilao itemLeilao;
}

