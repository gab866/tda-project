package br.edu.ifsul.cstsi.tda_gabriel_project.item_leilao;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/itens")
public class ItemLeilaoController {

    private final ItemLeilaoRepository itemLeilaoRepository;

    public ItemLeilaoController(ItemLeilaoRepository itemLeilaoRepository) {
        this.itemLeilaoRepository = itemLeilaoRepository;
    }

    @GetMapping
    public ResponseEntity<List<ItemLeilao>> findAll(){
        return ResponseEntity.ok(itemLeilaoRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemLeilao> findById(@PathVariable Long id){
        Optional<ItemLeilao> itemLeilao = itemLeilaoRepository.findById(id);
        if(itemLeilao.isPresent()){
            return ResponseEntity.ok(itemLeilao.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<ItemLeilao>> findByTitulo(@PathVariable String titulo){
        Optional<List<ItemLeilao>> itens = itemLeilaoRepository.findByTituloStartingWith(titulo);
        if(itens.isPresent() && !itens.get().isEmpty()){
            return ResponseEntity.ok(itens.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<URI> save(@RequestBody ItemLeilao item, UriComponentsBuilder uriBuilder){
        var i = itemLeilaoRepository.save(item);
        var location = uriBuilder.path("api/v1/itens/{id}").buildAndExpand(i.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ItemLeilao> update(@PathVariable Long id, @RequestBody ItemLeilao item){
        item.setId(id);
        var i = itemLeilaoRepository.save(item);
        return i != null ?
                ResponseEntity.ok(i) :
                ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity delete(@PathVariable Long id){
        if (itemLeilaoRepository.existsById(id)) {
            itemLeilaoRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
