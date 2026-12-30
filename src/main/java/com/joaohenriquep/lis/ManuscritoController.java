package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/manuscritos")
public class ManuscritoController {

    private final ManuscritoService service;

    public ManuscritoController(ManuscritoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Manuscrito> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Manuscrito buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Manuscrito> criar(@RequestBody NovoManuscritoRequest pedido) {
        Manuscrito novo = service.criar(pedido.titulo(), pedido.textoBruto());
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }

    @PostMapping("/{id}/organizacao")
    public Manuscrito entrarEmOrganizacao(@PathVariable Long id) {
        return service.entrarEmOrganizacao(id);
    }

    @PostMapping("/{id}/rascunho")
    public Manuscrito voltarAoRascunho(@PathVariable Long id) {
        return service.voltarAoRascunho(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        service.apagar(id);
        return ResponseEntity.noContent().build();
    }

}