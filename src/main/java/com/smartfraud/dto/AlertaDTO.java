package com.smartfraud.dto;

import com.smartfraud.model.EstadoAlerta;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AlertaDTO {
    private Long id;
    private Long transaccionId;
    private EstadoAlerta estado;
    private int riesgo;
    private String regla;
    private String mensaje;
    private Instant creadoEn;
}
