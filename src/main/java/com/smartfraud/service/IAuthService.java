package com.smartfraud.service;

import com.smartfraud.dto.AuthResponseDTO;
import com.smartfraud.dto.RegisterRequestDTO;

public interface IAuthService {
    AuthResponseDTO login(String usuario, String contrasena);
    AuthResponseDTO register(RegisterRequestDTO request);
    AuthResponseDTO refresh(String refreshToken);
}
