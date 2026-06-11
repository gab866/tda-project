package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import br.edu.ifsul.cstsi.tda_gabriel_project.lance.Lance;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "participantes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Participante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_participante")
    private String nome;

    @Column(name = "login_participante")
    private String login;

    @Column(name = "senha_participante")
    private String senha;

    @Column(name = "email_participante")
    private String email;

    @Column(name = "endereco_participante")
    private String endereco;

    @Column(name = "telefone_participante")
    private String telefone;

    @OneToMany(mappedBy = "participante")
    private List<Lance> lances;
}

