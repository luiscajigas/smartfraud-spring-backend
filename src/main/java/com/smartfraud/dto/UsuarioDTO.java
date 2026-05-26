package com.smartfraud.dto;

import com.smartfraud.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioDTO {
    private Long id;
    private String usuario;
    private Role rol;
    private String email;
    private String direccion;
    private String telefono;
}
