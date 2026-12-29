package com.joaohenriquep.lis;

import java.nio.charset.StandardCharsets;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TextoOrganizadoController {

    private final TextoOrganizadoService service;

    public TextoOrganizadoController(TextoOrganizadoService service) {
        this.service = service;
    }

    @GetMapping("/manuscritos/{id}/organizado")
    public TextoOrganizado organizado(@PathVariable Long id) {
        return service.montar(id);
    }

    @GetMapping("/manuscritos/{id}/exportar")
    public ResponseEntity<String> exportar(@PathVariable Long id) {
        String txt = service.exportarTxt(id);
        return ResponseEntity.ok()
                .contentType(new MediaType("text", "plain", StandardCharsets.UTF_8))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"manuscrito-" + id + ".txt\"")
                .body(txt);
    }
}