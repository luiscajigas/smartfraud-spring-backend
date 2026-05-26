package com.smartfraud.dto;

import com.smartfraud.model.EstadoAlerta;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlertaActualizarEstadoDTO {
    @NotNull
    private EstadoAlerta nuevoEstado;

    @Size(max = 300)
    private String comentario;
}
