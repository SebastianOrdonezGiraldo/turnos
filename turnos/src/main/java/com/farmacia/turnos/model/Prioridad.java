package com.farmacia.turnos.model;

public enum Prioridad {
    URGENTE(4),
    ADULTO_MAYOR(3),
    EMBARAZADA(2),
    NORMAL(1);

    private final int nivel;

    Prioridad(int nivel) {
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }
}
