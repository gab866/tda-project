package br.edu.ifsul.cstsi.tda_gabriel_project.autenticacao;

import br.edu.ifsul.cstsi.tda_gabriel_project.usuario.Usuario;
import org.springframework.data.repository.Repository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(exported = false)
public interface AutenticacaoRepository extends Repository<Usuario, Long> {
    Usuario findByEmail(String email);
}
