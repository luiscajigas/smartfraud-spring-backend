package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class MontoAltoRule extends ReglaFraude {
    private static final BigDecimal UMBRAL = new BigDecimal("1000.00");

    public MontoAltoRule() {
        super("MontoAltoRule");
    }

    @Override
    public int calcularPuntos(Transaccion transaccion) {
        return transaccion.getMonto().compareTo(UMBRAL) >= 0 ? 60 : 0;
    }

    @Override
    public String mensaje(Transaccion transaccion) {
        return "Monto alto detectado: " + transaccion.getMonto();
    }

    @Override
    public ReglaResultado evaluar(Transaccion transaccion) {
        int puntos = calcularPuntos(transaccion);
        if (puntos <= 0) {
            return null;
        }
        return new ReglaResultado(getNombre(), puntos, mensaje(transaccion));
    }
}
