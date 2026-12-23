package com.joaohenriquep.lis;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ManuscritoService {

    private final ManuscritoRepository repo;

    public ManuscritoService(ManuscritoRepository repo) {
        this.repo = repo;
    }

    public List<Manuscrito> listar() {
        return repo.findAll();
    }

    public Manuscrito criar(String titulo, String textoBruto) {
        if (textoBruto == null || textoBruto.isBlank()) {
            throw new PedidoInvalidoException("O texto nao pode ficar vazio");
        } else {
            Manuscrito manuscrito = new Manuscrito(titulo, textoBruto);
            return repo.save(manuscrito);
        }
    }

    public Manuscrito buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Manuscrito " + id + " nao encontrado"));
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

}
