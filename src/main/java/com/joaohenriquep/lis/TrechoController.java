package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/manuscritos/{manuscritoId}")
public class TrechoController {

    private final TrechoService service;

    public TrechoController(TrechoService service) {
        this.service = service;
    }

    @PostMapping("/trechos")
    public ResponseEntity<TrechoResposta> classificar(@PathVariable Long manuscritoId,
            @RequestBody ClassificarRequest pedido) {
        Trecho novo = service.classificar(manuscritoId, pedido.assuntoId(), pedido.inicio(), pedido.fim());
        return ResponseEntity.status(HttpStatus.CREATED).body(TrechoResposta.de(novo));
    }

    @GetMapping("/assuntos/{assuntoId}/trechos")
    public List<TrechoResposta> listar(@PathVariable Long manuscritoId, @PathVariable Long assuntoId) {
        return service.listarDoAssunto(manuscritoId, assuntoId).stream().map(TrechoResposta::de).toList();
    }

    @PostMapping("/trechos/{trechoId}/mover")
    public TrechoResposta mover(@PathVariable Long manuscritoId, @PathVariable Long trechoId,
            @RequestBody MoverRequest pedido) {
        return TrechoResposta.de(service.mover(manuscritoId, trechoId, pedido.assuntoId()));
    }

    @PostMapping("/trechos/{trechoId}/dividir")
    public List<TrechoResposta> dividir(@PathVariable Long manuscritoId, @PathVariable Long trechoId,
            @RequestBody DividirRequest pedido) {
        return service.dividir(manuscritoId, trechoId, pedido.posicao())
                .stream().map(TrechoResposta::de).toList();
    }

    @PutMapping("/trechos/{trechoId}/texto")
    public TrechoResposta editar(@PathVariable Long manuscritoId, @PathVariable Long trechoId,
            @RequestBody EditarTrechoRequest pedido) {
        return TrechoResposta.de(service.editar(manuscritoId, trechoId, pedido.texto()));
    }

    @PostMapping("/trechos/{trechoId}/restaurar")
    public TrechoResposta restaurar(@PathVariable Long manuscritoId, @PathVariable Long trechoId) {
        return TrechoResposta.de(service.restaurar(manuscritoId, trechoId));
    }

    @DeleteMapping("/trechos/{trechoId}")
    public ResponseEntity<Void> apagar(@PathVariable Long manuscritoId, @PathVariable Long trechoId) {
        service.apagar(manuscritoId, trechoId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/assuntos/{assuntoId}/trechos/ordem")
    public List<TrechoResposta> reordenar(@PathVariable Long manuscritoId, @PathVariable Long assuntoId,
            @RequestBody ReordenarRequest pedido) {
        return service.reordenar(manuscritoId, assuntoId, pedido.ids()).stream()
                .map(TrechoResposta::de)
                .toList();
    }
}