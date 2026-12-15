package com.joaohenriquep.lis;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}