package br.edu.ifsul.cstsi.tda_gabriel_project.item_leilao;

import br.edu.ifsul.cstsi.tda_gabriel_project.leilao.Leilao;
import br.edu.ifsul.cstsi.tda_gabriel_project.lance.Lance;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "itens_leilao")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ItemLeilao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo_item")
    private String titulo;

    @Column(name = "descricao_item")
    private String descricao;

    @Column(name = "lance_minimo")
    private double lance_minimo;

    @Column(name = "caminho_foto")
    private String caminho_foto;

    @Column(name = "arrematado")
    private Boolean arrematado;

    @ManyToOne
    @JoinColumn(name = "leilao_id")
    private Leilao leilao;

    @OneToMany(mappedBy = "itemLeilao")
    private List<Lance> lances;
}

