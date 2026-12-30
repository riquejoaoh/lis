package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manuscritos")
public class ManuscritoController {

    private final ManuscritoService service;

    public ManuscritoController(ManuscritoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ManuscritoResumo> listar() {
        return service.listar().stream().map(ManuscritoResumo::de).toList();
    }

    @GetMapping("/{id}")
    public ManuscritoResposta buscar(@PathVariable Long id) {
        return ManuscritoResposta.de(service.buscar(id));
    }

    @PostMapping
    public ResponseEntity<ManuscritoResposta> criar(@RequestBody NovoManuscritoRequest pedido) {
        Manuscrito novo = service.criar(pedido.titulo(), pedido.textoBruto());
        return ResponseEntity.status(HttpStatus.CREATED).body(ManuscritoResposta.de(novo));
    }

    @PostMapping("/{id}/organizacao")
    public ManuscritoResposta entrarEmOrganizacao(@PathVariable Long id) {
        return ManuscritoResposta.de(service.entrarEmOrganizacao(id));
    }

    @PostMapping("/{id}/rascunho")
    public ManuscritoResposta voltarAoRascunho(@PathVariable Long id) {
        return ManuscritoResposta.de(service.voltarAoRascunho(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        service.apagar(id);
        return ResponseEntity.noContent().build();
    }
}