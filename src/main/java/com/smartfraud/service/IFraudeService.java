package com.smartfraud.service;

import com.smartfraud.model.Transaccion;

public interface IFraudeService {
    void evaluarYGenerarAlertas(Transaccion transaccion);
}
