package com.example.backend.controller;

import com.example.backend.model.Plato;
import com.example.backend.service.PlatoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/platos")
@CrossOrigin(origins = "*")
public class PlatoController {

    private final PlatoService platoService;

    public PlatoController(PlatoService platoService) {
        this.platoService = platoService;
    }

    @GetMapping
    public List<Plato> obtenerTodos() {
        return platoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Plato obtenerPorId(@PathVariable Long id) {
        return platoService.obtenerPorId(id);
    }

    @PostMapping
    public Plato crear(@RequestBody Plato plato) {
        return platoService.crear(plato);
    }

    @PatchMapping("/{id}")
    public Plato actualizar(@PathVariable Long id, @RequestBody Plato plato) {
        return platoService.actualizar(id, plato);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        platoService.eliminar(id);
    }
}