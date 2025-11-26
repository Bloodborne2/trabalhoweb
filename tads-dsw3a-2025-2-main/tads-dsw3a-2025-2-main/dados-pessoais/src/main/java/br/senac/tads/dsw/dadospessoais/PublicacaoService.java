package br.senac.tads.dsw.dadospessoais;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class PublicacaoService {


    private final PublicacaoRepository repo;

    public PublicacaoService(PublicacaoRepository repo) {
        this.repo = repo;
    }

    public List<Publicacao> findAll() {
        return repo.findAll();
    }

    public Publicacao findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Publicacao create(Publicacao p) {
        return repo.save(p);
    }

    public Publicacao update(Long id, Publicacao p) {
        p.setId(id);
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
