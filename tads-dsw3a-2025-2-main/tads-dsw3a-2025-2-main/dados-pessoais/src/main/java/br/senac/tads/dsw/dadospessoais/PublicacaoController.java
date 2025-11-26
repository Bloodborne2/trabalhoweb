package br.senac.tads.dsw.dadospessoais;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/posts")
@CrossOrigin(origins = "*")
public class PublicacaoController {

    @Autowired
    private final PublicacaoService service;

    public PublicacaoController(PublicacaoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Publicacao> listAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Publicacao> getOne(@PathVariable Long id) {
        Publicacao p = service.findById(id);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<Publicacao> create(@RequestBody @Valid Publicacao p) {
        Publicacao saved = service.create(p);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody @Valid Publicacao p) {
        if (service.findById(id) == null) return ResponseEntity.notFound().build();
        service.update(id, p);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (service.findById(id) == null) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
