package com.joaohenriquep.lis;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AssuntoService {

    private final AssuntoRepository repo;
    private final ManuscritoService manuscritoService;

    public AssuntoService(AssuntoRepository repo, ManuscritoService manuscritoService) {
        this.repo = repo;
        this.manuscritoService = manuscritoService;
    }

    public List<Assunto> listarDoManuscrito(Long manuscritoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findByManuscritoIdOrderByOrdemAsc(manuscritoId);
    }

    public Assunto criar(Long manuscritoId, String nome) {
        if (nome == null || nome.isBlank()) {
            throw new PedidoInvalidoException("O nome do assunto nao pode ficar vazio");
        }
        Manuscrito manuscrito = manuscritoService.buscar(manuscritoId);
        int ordem = repo.findByManuscritoIdOrderByOrdemAsc(manuscritoId).size() + 1;
        return repo.save(new Assunto(manuscrito, nome.trim(), ordem));
    }
}