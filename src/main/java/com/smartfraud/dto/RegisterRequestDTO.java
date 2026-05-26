package com.smartfraud.dto;

import com.smartfraud.model.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {
    @NotBlank
    @Size(min = 3, max = 5)
    private String usuario;

    @NotBlank
    @Size(min = 5, max = 80)
    private String contrasena;

    @NotNull
    private Role rol;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    @NotBlank
    @Size(max = 180)
    private String direccion;

    @NotBlank
    @Size(max = 30)
    @Pattern(regexp = "^[0-9]{10}$")
    private String telefono;

    @Size(max = 120)
    private String nombreCompleto;

    @Size(max = 120)
    private String area;
}
