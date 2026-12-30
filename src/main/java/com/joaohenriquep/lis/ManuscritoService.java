package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ManuscritoService {

    private final ManuscritoRepository repo;
    private final AssuntoRepository assuntoRepo;
    private final TrechoRepository trechoRepo;

    public ManuscritoService(ManuscritoRepository repo, AssuntoRepository assuntoRepo,
            TrechoRepository trechoRepo) {
        this.repo = repo;
        this.assuntoRepo = assuntoRepo;
        this.trechoRepo = trechoRepo;
    }

    public List<Manuscrito> listar() {
        return repo.findAll();
    }

    public Manuscrito criar(String titulo, String textoBruto) {
        if (textoBruto == null || textoBruto.isBlank()) {
            throw new PedidoInvalidoException("O texto nao pode ficar vazio");
        }
        return repo.save(new Manuscrito(titulo, textoBruto));
    }

    public Manuscrito buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Manuscrito " + id + " nao encontrado"));
    }

    public Manuscrito entrarEmOrganizacao(Long id) {
        Manuscrito m = buscar(id);
        m.entrarEmOrganizacao();
        return repo.save(m);
    }

    public Manuscrito voltarAoRascunho(Long id) {
        Manuscrito m = buscar(id);
        m.voltarAoRascunho();
        return repo.save(m);
    }

    @Transactional
    public void apagar(Long id) {
        Manuscrito m = buscar(id);

        trechoRepo.deleteByManuscritoId(id);
        trechoRepo.flush();

        assuntoRepo.deleteByManuscritoId(id);
        assuntoRepo.flush();

        repo.delete(m);
    }
}