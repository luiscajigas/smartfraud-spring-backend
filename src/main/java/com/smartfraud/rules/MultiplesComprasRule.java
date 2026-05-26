package com.smartfraud.rules;

import com.smartfraud.model.Transaccion;
import com.smartfraud.repository.TransaccionRepository;
import java.time.Duration;
import java.time.Instant;
import org.springframework.stereotype.Component;

@Component
public class MultiplesComprasRule extends ReglaFraude {
    private final TransaccionRepository transaccionRepository;

    public MultiplesComprasRule(TransaccionRepository transaccionRepository) {
        super("MultiplesComprasRule");
        this.transaccionRepository = transaccionRepository;
    }

    @Override
    public int calcularPuntos(Transaccion transaccion) {
        Instant after = transaccion.getFechaHora().minus(Duration.ofMinutes(2));
        long count = transaccionRepository.countByUsuarioAndFechaHoraAfter(transaccion.getUsuario(), after);
        return count >= 3 ? 25 : 0;
    }

    @Override
    public String mensaje(Transaccion transaccion) {
        return "Multiples compras en corto periodo";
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
