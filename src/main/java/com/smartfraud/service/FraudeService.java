package com.smartfraud.service;

import com.smartfraud.model.AlertaFraude;
import com.smartfraud.model.Transaccion;
import com.smartfraud.repository.AlertaFraudeRepository;
import com.smartfraud.rules.ReglaFraude;
import com.smartfraud.rules.ReglaResultado;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraudeService implements IFraudeService {
    @Autowired
    private List<ReglaFraude> reglas;

    @Autowired
    private AlertaFraudeRepository alertaFraudeRepository;

    @Override
    public void evaluarYGenerarAlertas(Transaccion transaccion) {
        if (transaccion == null) {
            throw new IllegalArgumentException("La transacción es requerida");
        }
        for (ReglaFraude regla : reglas) {  //
            ReglaResultado resultado = regla.evaluar(transaccion);
            if (resultado == null) {
                continue;
            }

            AlertaFraude alerta = new AlertaFraude();
            alerta.setTransaccion(transaccion);
            alerta.setRiesgo(resultado.puntosRiesgo());
            alerta.setRegla(resultado.regla());
            alerta.setMensaje(resultado.mensaje());
            alertaFraudeRepository.save(alerta);
        }
    }
}
