package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import lombok.Data;

@Data
public class ParticipanteDtoPut {
    private String nome;
    private String email;
    private String endereco;
    private String telefone;

    public void updateEntity(Participante p) {
        if (this.nome != null) p.setNome(this.nome);
        if (this.email != null) p.setEmail(this.email);
        if (this.endereco != null) p.setEndereco(this.endereco);
        if (this.telefone != null) p.setTelefone(this.telefone);
    }
}
