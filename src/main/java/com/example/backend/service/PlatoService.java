package com.example.backend.service;

import com.example.backend.model.Plato;
import com.example.backend.repository.PlatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatoService {

    private final PlatoRepository platoRepository;

    public PlatoService(PlatoRepository platoRepository) {
        this.platoRepository = platoRepository;
    }

    public List<Plato> obtenerTodos() {
        return platoRepository.findAll();
    }

    public Plato obtenerPorId(Long id) {
        return platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado con id: " + id));
    }

    public Plato crear(Plato plato) {
        return platoRepository.save(plato);
    }

    public Plato actualizar(Long id, Plato platoActualizado) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado con id: " + id));

        if (platoActualizado.getTitulo() != null) {
            plato.setTitulo(platoActualizado.getTitulo());
        }

        if (platoActualizado.getDescripcion() != null) {
            plato.setDescripcion(platoActualizado.getDescripcion());
        }

        if (platoActualizado.getPrecio() != null) {
            plato.setPrecio(platoActualizado.getPrecio());
        }

        if (platoActualizado.getFoto() != null) {
            plato.setFoto(platoActualizado.getFoto());
        }

        return platoRepository.save(plato);
    }

    public void eliminar(Long id) {
        Plato plato = platoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plato no encontrado con id: " + id));

        platoRepository.delete(plato);
    }
}