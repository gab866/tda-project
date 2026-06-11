package br.edu.ifsul.cstsi.tda_gabriel_project.leilao;

import br.edu.ifsul.cstsi.tda_gabriel_project.item_leilao.ItemLeilao;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "leiloes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Leilao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_inicio")
    private LocalDate dataInicio;

    @Column(name = "hora_inicio")
    private LocalTime horaInicio;

    @Column(name = "data_final")
    private LocalDate dataFinal;

    @Column(name = "hora_final")
    private LocalTime horaFinal;

    @OneToMany(mappedBy = "leilao", cascade = CascadeType.ALL)
    private List<ItemLeilao> itens;
}

