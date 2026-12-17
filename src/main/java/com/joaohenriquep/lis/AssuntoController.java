package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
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
    public List<Assunto> listar(@PathVariable Long manuscritoId) {
        return service.listarDoManuscrito(manuscritoId);
    }

    @PostMapping
    public ResponseEntity<Assunto> criar(@PathVariable Long manuscritoId,
                                         @RequestBody NovoAssuntoRequest pedido) {
        Assunto novo = service.criar(manuscritoId, pedido.nome());
        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
    }
}