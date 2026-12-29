package com.joaohenriquep.lis;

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
}