package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;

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

        Assunto a = buscarAssunto(manuscritoId, assuntoId);

        String bruto = m.getTextoBruto();
        if (bruto == null || inicio < 0 || fim > bruto.length() || inicio >= fim) {
            throw new PedidoInvalidoException("A selecao esta fora do texto");
        }
        String texto = bruto.substring(inicio, fim);
        if (texto.isBlank()) {
            throw new PedidoInvalidoException("A selecao esta vazia");
        }

        return repo.save(new Trecho(m, a, texto, proximaOrdem(assuntoId), inicio, fim));
    }

    public Trecho mover(Long manuscritoId, Long trechoId, Long assuntoId) {
        Trecho t = buscarTrecho(manuscritoId, trechoId);
        Assunto destino = buscarAssunto(manuscritoId, assuntoId);

        if (t.getAssunto() != null && t.getAssunto().getId().equals(assuntoId)) {
            return t;
        }

        t.moverPara(destino, proximaOrdem(assuntoId));
        return repo.save(t);
    }

    @Transactional
    public List<Trecho> dividir(Long manuscritoId, Long trechoId, int posicao) {
        Trecho t = buscarTrecho(manuscritoId, trechoId);

        if (posicao <= 0 || posicao >= t.getTexto().length()) {
            throw new PedidoInvalidoException("O corte precisa ficar dentro do trecho");
        }

        if (t.getAssunto() != null) {
            for (Trecho outro : repo.findByAssuntoIdOrderByOrdemAsc(t.getAssunto().getId())) {
                if (outro.getOrdem() > t.getOrdem()) {
                    outro.descerUmaPosicao();
                }
            }
        }

        Trecho novo = t.dividirEm(posicao);
        repo.save(t);
        repo.save(novo);
        return List.of(t, novo);
    }

    public Trecho editar(Long manuscritoId, Long trechoId, String novoTexto) {
        Trecho t = buscarTrecho(manuscritoId, trechoId);

        if (novoTexto == null || novoTexto.isBlank()) {
            throw new PedidoInvalidoException("O texto do trecho nao pode ficar vazio");
        }

        t.editarTexto(novoTexto);
        return repo.save(t);
    }

    public Trecho restaurar(Long manuscritoId, Long trechoId) {
        Trecho t = buscarTrecho(manuscritoId, trechoId);

        if (t.getTextoOriginal() == null) {
            throw new PedidoInvalidoException("Esse trecho nao tem texto original para restaurar");
        }

        t.restaurarOriginal();
        return repo.save(t);
    }

    public void apagar(Long manuscritoId, Long trechoId) {
        Trecho t = buscarTrecho(manuscritoId, trechoId);
        repo.delete(t);
    }

    @Transactional
    public List<Trecho> reordenar(Long manuscritoId, Long assuntoId, List<Long> ids) {
        buscarAssunto(manuscritoId, assuntoId);
        List<Trecho> atuais = repo.findByAssuntoIdOrderByOrdemAsc(assuntoId);
        List<Long> idsAtuais = atuais.stream().map(Trecho::getId).toList();

        if (ids == null || ids.size() != idsAtuais.size()
                || !new HashSet<>(ids).equals(new HashSet<>(idsAtuais))) {
            throw new PedidoInvalidoException("A lista precisa ter todos os trechos do assunto, cada um uma vez");
        }

        for (Trecho t : atuais) {
            t.mudarOrdem(ids.indexOf(t.getId()) + 1);
        }

        return repo.findByAssuntoIdOrderByOrdemAsc(assuntoId);
    }

    public List<Trecho> listarDoAssunto(Long manuscritoId, Long assuntoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findByAssuntoIdOrderByOrdemAsc(assuntoId);
    }

    private Trecho buscarTrecho(Long manuscritoId, Long trechoId) {
        manuscritoService.buscar(manuscritoId);
        return repo.findById(trechoId)
                .filter(x -> x.getManuscrito().getId().equals(manuscritoId))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Trecho " + trechoId + " nao encontrado"));
    }

    private Assunto buscarAssunto(Long manuscritoId, Long assuntoId) {
        if (assuntoId == null) {
            throw new PedidoInvalidoException("Escolha um assunto");
        }
        Assunto a = assuntoRepo.findById(assuntoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Assunto " + assuntoId + " nao encontrado"));
        if (!a.getManuscrito().getId().equals(manuscritoId)) {
            throw new PedidoInvalidoException("Esse assunto e de outro manuscrito");
        }
        return a;
    }

    private int proximaOrdem(Long assuntoId) {
        List<Trecho> lista = repo.findByAssuntoIdOrderByOrdemAsc(assuntoId);
        return lista.isEmpty() ? 1 : lista.get(lista.size() - 1).getOrdem() + 1;
    }
}