package com.smartfraud.dto;

import com.smartfraud.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponseDTO {
    private String token;
    private String refreshToken;
    private String usuario;
    private Role rol;
}
