package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import lombok.Data;

@Data
public class ParticipanteDtoPost {
    private String nome;
    private String login;
    private String senha;
    private String email;
    private String endereco;
    private String telefone;

    public Participante toEntity() {
        Participante p = new Participante();
        p.setNome(this.nome);
        p.setLogin(this.login);
        p.setSenha(this.senha);
        p.setEmail(this.email);
        p.setEndereco(this.endereco);
        p.setTelefone(this.telefone);
        return p;
    }
}
