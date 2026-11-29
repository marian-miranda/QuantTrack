
package com.quanttrack.quanttrack.service;

import com.quanttrack.quanttrack.entity.Activo;
import com.quanttrack.quanttrack.repository.ActivoRepository;

import java.util.Optional;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ActivoService {

    private final ActivoRepository activoRepository;

    public ActivoService(ActivoRepository activoRepository) {
        this.activoRepository = activoRepository;
    }

    public List<Activo> obtenerActivos() {
        return activoRepository.findAll();
    }

    public Activo guardarActivo(Activo activo) {
        return activoRepository.save(activo);
    }

    public Optional<Activo> obtenerActivoPorId(Integer id) {
    return activoRepository.findById(id);
    }

    public void eliminarActivo(Integer id) {
    activoRepository.deleteById(id);
    }
    
}
