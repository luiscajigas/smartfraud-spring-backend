package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;

public interface Notificable {
    String mensaje(Transaccion transaccion);
}
