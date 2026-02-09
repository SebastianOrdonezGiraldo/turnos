package com.farmacia.turnos.service;

import com.farmacia.turnos.model.Prioridad;
import com.farmacia.turnos.model.Turno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TurnoService {

    private final AtomicLong idGen = new AtomicLong(1);
    private final AtomicLong llegadaGen = new AtomicLong(1);

    // Mayor prioridad primero, si empata: menor llegada primero
    private final Comparator<Turno> comparador = (a, b) -> {
        int p = Integer.compare(b.getPrioridad().getNivel(), a.getPrioridad().getNivel());
        if (p != 0) return p;
        return Long.compare(a.getLlegada(), b.getLlegada());
    };

    private final PriorityQueue<Turno> cola = new PriorityQueue<>(comparador);

    public synchronized Turno crearTurno(String nombre, String medicamento, Prioridad prioridad) {
        if (nombre == null || nombre.isBlank()) nombre = "SinNombre";
        if (medicamento == null || medicamento.isBlank()) medicamento = "No especificado";
        if (prioridad == null) prioridad = Prioridad.NORMAL;

        Turno t = new Turno(
                idGen.getAndIncrement(),
                nombre.trim(),
                medicamento.trim(),
                prioridad,
                llegadaGen.getAndIncrement()
        );
        cola.add(t);
        return t;
    }

    public synchronized Turno atender() {
        return cola.poll(); // saca el de mayor prioridad
    }

    public synchronized List<Turno> verColaOrdenada() {
        // PriorityQueue no devuelve elementos ordenados al iterarla,
        // por eso se copia y se ordena para mostrar.
        List<Turno> lista = new ArrayList<>(cola);
        lista.sort(comparador);
        return lista;
    }

    public synchronized void reset() {
        cola.clear();
        idGen.set(1);
        llegadaGen.set(1);
    }
}
