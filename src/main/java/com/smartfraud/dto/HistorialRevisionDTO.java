package com.smartfraud.dto;

import com.smartfraud.model.EstadoAlerta;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class HistorialRevisionDTO {
    private Long id;
    private EstadoAlerta estadoAnterior;
    private EstadoAlerta estadoNuevo;
    private String comentario;
    private String analista;
    private Instant creadoEn;
}
