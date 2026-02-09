package com.farmacia.turnos.controller;

import com.farmacia.turnos.model.Prioridad;
import com.farmacia.turnos.model.Turno;
import com.farmacia.turnos.service.TurnoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TurnoController {

    private final TurnoService service;

    public TurnoController(TurnoService service) {
        this.service = service;
    }

    @PostMapping("/turnos")
    public Turno crear(@RequestBody Map<String, String> body) {
        String nombre = body.get("nombre");
        String medicamento = body.get("medicamento");
        String p = body.getOrDefault("prioridad", "NORMAL");

        Prioridad prioridad;
        try {
            prioridad = Prioridad.valueOf(p);
        } catch (Exception e) {
            prioridad = Prioridad.NORMAL;
        }

        return service.crearTurno(nombre, medicamento, prioridad);
    }

    @PostMapping("/atender")
    public ResponseEntity<?> atender() {
        Turno t = service.atender();
        if (t == null) return ResponseEntity.ok(Map.of("mensaje", "No hay turnos en espera"));
        return ResponseEntity.ok(t);
    }

    @GetMapping("/cola")
    public List<Turno> cola() {
        return service.verColaOrdenada();
    }

    @PostMapping("/reset")
    public ResponseEntity<?> reset() {
        service.reset();
        return ResponseEntity.ok(Map.of("mensaje", "Cola reiniciada"));
    }
}
