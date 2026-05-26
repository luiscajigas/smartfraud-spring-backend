package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;

public interface CalculableRiesgo {
    int calcularPuntos(Transaccion transaccion);
}
