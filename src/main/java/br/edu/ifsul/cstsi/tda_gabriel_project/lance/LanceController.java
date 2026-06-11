package br.edu.ifsul.cstsi.tda_gabriel_project.lance;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/lances")
public class LanceController {

    private final LanceRepository lanceRepository;

    public LanceController(LanceRepository lanceRepository) {
        this.lanceRepository = lanceRepository;
    }

    @GetMapping
    public ResponseEntity<List<Lance>> findAll(){
        return ResponseEntity.ok(lanceRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lance> findById(@PathVariable Long id){
        Optional<Lance> lance = lanceRepository.findById(id);
        if(lance.isPresent()){
            return ResponseEntity.ok(lance.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<URI> save(@RequestBody Lance lance, UriComponentsBuilder uriBuilder){
        var l = lanceRepository.save(lance);
        var location = uriBuilder.path("api/v1/lances/{id}").buildAndExpand(l.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Lance> update(@PathVariable Long id, @RequestBody Lance lance){
        lance.setId(id);
        var l = lanceRepository.save(lance);
        return l != null ?
                ResponseEntity.ok(l) :
                ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity delete(@PathVariable Long id){
        if (lanceRepository.existsById(id)) {
            lanceRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
