
package com.quanttrack.quanttrack.controller;

import com.quanttrack.quanttrack.entity.Activo;
import com.quanttrack.quanttrack.service.ActivoService;

import org.springframework.http.ResponseEntity;

import java.util.Optional;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/activos")
public class ActivoController {

    private final ActivoService activoService;

    public ActivoController(ActivoService activoService) {
        this.activoService = activoService;
    }

    @GetMapping
    public List<Activo> obtenerActivos() {
        return activoService.obtenerActivos();
    }

    @PostMapping
    public Activo guardarActivo(@RequestBody Activo activo) {
        return activoService.guardarActivo(activo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Activo> obtenerActivoPorId(
          @PathVariable Integer id) {

        return activoService.obtenerActivoPorId(id)
             .map(ResponseEntity::ok)
             .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Activo> actualizarActivo(
        @PathVariable Integer id,
        @RequestBody Activo activo) {

    Optional<Activo> existente =
            activoService.obtenerActivoPorId(id);

    if (existente.isEmpty()) {
        return ResponseEntity.notFound().build();
    }

    Activo actual = existente.get();

    actual.setTicker(activo.getTicker());
    actual.setNombre(activo.getNombre());
    actual.setTipo(activo.getTipo());
    actual.setMercado(activo.getMercado());

    return ResponseEntity.ok(
            activoService.guardarActivo(actual));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarActivo(
        @PathVariable Integer id) {

    Optional<Activo> existente =
            activoService.obtenerActivoPorId(id);

    if (existente.isEmpty()) {
        return ResponseEntity.notFound().build();
    }

    activoService.eliminarActivo(id);

    return ResponseEntity.noContent().build();
    }



}
