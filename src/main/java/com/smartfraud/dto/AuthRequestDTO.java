package com.smartfraud.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRequestDTO {
    @NotBlank
    private String usuario;

    @NotBlank
    private String contrasena;
}
