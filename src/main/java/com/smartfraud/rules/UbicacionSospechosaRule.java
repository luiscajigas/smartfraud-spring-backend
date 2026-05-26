package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class UbicacionSospechosaRule extends ReglaFraude {
    private static final Set<String> UBICACIONES = Set.of("UNKNOWN", "DESCONOCIDA", "VPN");

    public UbicacionSospechosaRule() {
        super("UbicacionSospechosaRule");
    }

    @Override
    public int calcularPuntos(Transaccion transaccion) {
        String u = transaccion.getUbicacion() == null ? "" : transaccion.getUbicacion().trim().toUpperCase();
        return UBICACIONES.contains(u) ? 30 : 0;
    }

    @Override
    public String mensaje(Transaccion transaccion) {
        return "Ubicacion sospechosa: " + transaccion.getUbicacion();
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
