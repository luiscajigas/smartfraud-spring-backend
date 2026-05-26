package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.springframework.stereotype.Component;

@Component
public class HorarioInusualRule extends ReglaFraude {
    public HorarioInusualRule() {
        super("HorarioInusualRule");
    }

    @Override
    public int calcularPuntos(Transaccion transaccion) {
        ZonedDateTime zdt = ZonedDateTime.ofInstant(transaccion.getFechaHora(), ZoneId.systemDefault());
        int hour = zdt.getHour();
        return hour >= 0 && hour < 5 ? 20 : 0;
    }

    @Override
    public String mensaje(Transaccion transaccion) {
        return "Transaccion en horario inusual";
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
