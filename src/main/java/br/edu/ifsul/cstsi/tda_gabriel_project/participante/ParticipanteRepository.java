package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
    Optional<List<Participante>> findByNomeStartingWith(String nome);
}


