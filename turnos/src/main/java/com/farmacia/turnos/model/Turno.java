package com.farmacia.turnos.model;

public class Turno {
    private long id;
    private String nombre;
    private String medicamento;
    private Prioridad prioridad;
    private long llegada; // desempate FIFO

    public Turno() {}

    public Turno(long id, String nombre, String medicamento, Prioridad prioridad, long llegada) {
        this.id = id;
        this.nombre = nombre;
        this.medicamento = medicamento;
        this.prioridad = prioridad;
        this.llegada = llegada;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMedicamento() { return medicamento; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }

    public Prioridad getPrioridad() { return prioridad; }
    public void setPrioridad(Prioridad prioridad) { this.prioridad = prioridad; }

    public long getLlegada() { return llegada; }
    public void setLlegada(long llegada) { this.llegada = llegada; }
}
