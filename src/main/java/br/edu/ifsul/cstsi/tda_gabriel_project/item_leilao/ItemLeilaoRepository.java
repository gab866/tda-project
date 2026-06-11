package br.edu.ifsul.cstsi.tda_gabriel_project.item_leilao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ItemLeilaoRepository extends JpaRepository<ItemLeilao, Long> {
    Optional<List<ItemLeilao>> findByTituloStartingWith(String titulo);
}


