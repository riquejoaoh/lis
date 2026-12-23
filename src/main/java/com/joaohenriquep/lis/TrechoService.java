package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TrechoService {

    private final TrechoRepository repo;
    private final AssuntoRepository assuntoRepo;
    private final ManuscritoService manuscritoService;

    public TrechoService(TrechoRepository repo, AssuntoRepository assuntoRepo,
                         ManuscritoService manuscritoService) {
        this.repo = repo;
        this.assuntoRepo = assuntoRepo;
        this.manuscritoService = manuscritoService;
    }

    public Trecho classificar(Long manuscritoId, Long assuntoId, int inicio, int fim) {
        Manuscrito m = manuscritoService.buscar(manuscritoId);

        if (m.getModo() != Modo.ORGANIZACAO) {
            throw new PedidoInvalidoException("So da para classificar no modo organizacao");
        }

        if (assuntoId == null) {
            throw new PedidoInvalidoException("Escolha um assunto");
        }
        Assunto a = assuntoRepo.findById(assuntoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Assunto " + assuntoId + " nao encontrado"));
        if (!a.getManuscrito().getId().equals(manuscritoId)) {
            throw new PedidoInvalidoException("Esse assunto e de outro manuscrito");
        }

        String bruto = m.getTextoBruto();
        if (bruto == null || inicio < 0 || fim > bruto.length() || inicio >= fim) {
            throw new PedidoInvalidoException("A selecao esta fora do texto");
        }
        String texto = bruto.substring(inicio, fim);
        if (texto.isBlank()) {
            throw new PedidoInvalidoException("A selecao esta vazia");
        }

        int ordem = repo.findByAssuntoIdOrderByOrdemAsc(assuntoId).size() + 1;
        return repo.save(new Trecho(m, a, texto, ordem, inicio, fim));
    }

    public List<Trecho> listarDoAssunto(Long manuscritoId, Long assuntoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findByAssuntoIdOrderByOrdemAsc(assuntoId);
    }
}