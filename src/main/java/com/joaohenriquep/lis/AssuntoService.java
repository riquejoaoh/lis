package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssuntoService {

    private final AssuntoRepository repo;
    private final ManuscritoService manuscritoService;
    private final TrechoRepository trechoRepo;

    public AssuntoService(AssuntoRepository repo, ManuscritoService manuscritoService,
            TrechoRepository trechoRepo) {
        this.repo = repo;
        this.manuscritoService = manuscritoService;
        this.trechoRepo = trechoRepo;
    }

    public List<Assunto> listarDoManuscrito(Long manuscritoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findByManuscritoIdOrderByOrdemAsc(manuscritoId);
    }

    public Assunto criar(Long manuscritoId, String nome) {
        Manuscrito m = manuscritoService.buscar(manuscritoId);
        if (nome == null || nome.isBlank()) {
            throw new PedidoInvalidoException("O nome do assunto nao pode ficar vazio");
        }
        return repo.save(new Assunto(m, nome.trim(), proximaOrdem(manuscritoId)));
    }

    @Transactional
    public void apagar(Long manuscritoId, Long assuntoId) {
        Assunto a = buscar(manuscritoId, assuntoId);

        for (Trecho t : trechoRepo.findByAssuntoIdOrderByOrdemAsc(assuntoId)) {
            t.ficarSemAssunto();
        }
        trechoRepo.flush();

        repo.delete(a);
    }

    public Assunto renomear(Long manuscritoId, Long assuntoId, String novoNome) {
        Assunto a = buscar(manuscritoId, assuntoId);

        if (novoNome == null || novoNome.isBlank()) {
            throw new PedidoInvalidoException("O nome do assunto nao pode ficar vazio");
        }

        a.renomear(novoNome.trim());
        return repo.save(a);
    }

    private Assunto buscar(Long manuscritoId, Long assuntoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findById(assuntoId)
                .filter(a -> a.getManuscrito().getId().equals(manuscritoId))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Assunto " + assuntoId + " nao encontrado"));
    }

    private int proximaOrdem(Long manuscritoId) {
        List<Assunto> lista = repo.findByManuscritoIdOrderByOrdemAsc(manuscritoId);
        return lista.isEmpty() ? 1 : lista.get(lista.size() - 1).getOrdem() + 1;
    }
}