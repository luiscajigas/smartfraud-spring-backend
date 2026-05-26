package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;

public abstract class ReglaFraude implements Notificable, CalculableRiesgo {
    private final String nombre;

    protected ReglaFraude(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract ReglaResultado evaluar(Transaccion transaccion);
}
