package br.edu.ifsul.cstsi.tda_gabriel_project.leilao;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/leiloes")
public class LeilaoController {

    private final LeilaoRepository leilaoRepository;

    public LeilaoController(LeilaoRepository leilaoRepository) {
        this.leilaoRepository = leilaoRepository;
    }

    @GetMapping
    public ResponseEntity<List<Leilao>> findAll(){
        return ResponseEntity.ok(leilaoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leilao> findById(@PathVariable Long id){
        Optional<Leilao> leilao = leilaoRepository.findById(id);
        if(leilao.isPresent()){
            return ResponseEntity.ok(leilao.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<URI> save(@RequestBody Leilao leilao, UriComponentsBuilder uriBuilder){
        var l = leilaoRepository.save(leilao);
        var location = uriBuilder.path("api/v1/leiloes/{id}").buildAndExpand(l.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Leilao> update(@PathVariable Long id, @RequestBody Leilao leilao){
        leilao.setId(id);
        var l = leilaoRepository.save(leilao);
        return l != null ?
                ResponseEntity.ok(l) :
                ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity delete(@PathVariable Long id){
        if (leilaoRepository.existsById(id)) {
            leilaoRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
