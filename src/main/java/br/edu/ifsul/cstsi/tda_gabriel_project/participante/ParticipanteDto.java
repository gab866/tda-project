package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import lombok.Data;

@Data
public class ParticipanteDto {
    private Long id;
    private String nome;
    private String login;
    private String email;
    private String endereco;
    private String telefone;

    public static ParticipanteDto create(Participante p) {
        ParticipanteDto dto = new ParticipanteDto();
        dto.setId(p.getId());
        dto.setNome(p.getNome());
        dto.setLogin(p.getLogin());
        dto.setEmail(p.getEmail());
        dto.setEndereco(p.getEndereco());
        dto.setTelefone(p.getTelefone());
        return dto;
    }
}
