package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/manuscritos/{manuscritoId}/assuntos")
public class AssuntoController {

    private final AssuntoService service;

    public AssuntoController(AssuntoService service) {
        this.service = service;
    }

    @GetMapping
    public List<AssuntoResposta> listar(@PathVariable Long manuscritoId) {
        return service.listarDoManuscrito(manuscritoId).stream()
                .map(AssuntoResposta::de)
                .toList();
    }

    @PostMapping
    public ResponseEntity<AssuntoResposta> criar(@PathVariable Long manuscritoId,
            @RequestBody NovoAssuntoRequest pedido) {
        Assunto novo = service.criar(manuscritoId, pedido.nome());
        return ResponseEntity.status(HttpStatus.CREATED).body(AssuntoResposta.de(novo));
    }

    @DeleteMapping("/{assuntoId}")
    public ResponseEntity<Void> apagar(@PathVariable Long manuscritoId, @PathVariable Long assuntoId) {
        service.apagar(manuscritoId, assuntoId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{assuntoId}/nome")
    public AssuntoResposta renomear(@PathVariable Long manuscritoId, @PathVariable Long assuntoId,
            @RequestBody NovoAssuntoRequest pedido) {
        return AssuntoResposta.de(service.renomear(manuscritoId, assuntoId, pedido.nome()));
    }

    @PutMapping("/ordem")
    public List<AssuntoResposta> reordenar(@PathVariable Long manuscritoId,
            @RequestBody ReordenarRequest pedido) {
        return service.reordenar(manuscritoId, pedido.ids()).stream()
                .map(AssuntoResposta::de)
                .toList();
    }
}