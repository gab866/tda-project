package br.edu.ifsul.cstsi.tda_gabriel_project.participante;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/participantes")
public class ParticipanteController {

    private final ParticipanteRepository participanteRepository;

    public ParticipanteController(ParticipanteRepository participanteRepository) {
        this.participanteRepository = participanteRepository;
    }

    @GetMapping
    public ResponseEntity<List<ParticipanteDto>> findAll(){
        return ResponseEntity.ok(participanteRepository.findAll().stream().map(ParticipanteDto::create).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipanteDto> findById(@PathVariable Long id){
        Optional<Participante> participante = participanteRepository.findById(id);
        if(participante.isPresent()){
            return ResponseEntity.ok(ParticipanteDto.create(participante.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<ParticipanteDto>> findByName(@PathVariable String nome){
        Optional<List<Participante>> participantes = participanteRepository.findByNomeStartingWith(nome);
        if(participantes.isPresent() && !participantes.get().isEmpty()){
            return ResponseEntity.ok(participantes.get().stream().map(ParticipanteDto::create).toList());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<URI> save(@RequestBody ParticipanteDtoPost dto, UriComponentsBuilder uriBuilder){
        var p = participanteRepository.save(dto.toEntity());
        var location = uriBuilder.path("api/v1/participantes/{id}").buildAndExpand(p.getId()).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ParticipanteDto> update(@PathVariable Long id, @RequestBody ParticipanteDtoPut dto){
        Optional<Participante> optional = participanteRepository.findById(id);
        if (optional.isPresent()) {
            Participante p = optional.get();
            dto.updateEntity(p);
            participanteRepository.save(p);
            return ResponseEntity.ok(ParticipanteDto.create(p));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity delete(@PathVariable Long id){
        if (participanteRepository.existsById(id)) {
            participanteRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
