package com.smartfraud.service;

import com.smartfraud.dto.AuthResponseDTO;
import com.smartfraud.dto.RegisterRequestDTO;
import com.smartfraud.model.Cliente;
import com.smartfraud.model.Role;
import com.smartfraud.model.Usuario;
import com.smartfraud.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.smartfraud.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements IAuthService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Override
    public AuthResponseDTO login(String usuario, String contrasena) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El usuario es requerido");
        }
        if (contrasena == null || contrasena.isBlank()) {
            throw new IllegalArgumentException("La contraseña es requerida");
        }
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(usuario, contrasena)
        );
        Usuario u = (Usuario) auth.getPrincipal();

        String token = jwtService.generarAccessToken(u);
        String refreshToken = jwtService.generarRefreshToken(u);
        return new AuthResponseDTO(token, refreshToken, u.getUsername(), u.getRole());
    }

    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La solicitud es requerida");
        }
        if (usuarioRepository.existsByUsername(request.getUsuario())) {
            throw new IllegalArgumentException("El usuario ya existe");
        }

        Cliente nuevo = new Cliente();
        nuevo.setNombreCompleto(request.getNombreCompleto() == null ? "Cliente" : request.getNombreCompleto());

        nuevo.setUsername(request.getUsuario());
        nuevo.setPassword(passwordEncoder.encode(request.getContrasena()));
        nuevo.setRole(Role.CLIENTE);
        nuevo.setEmail(request.getEmail());
        nuevo.setDireccion(request.getDireccion());
        nuevo.setTelefono(request.getTelefono());
        Usuario saved = usuarioRepository.save(nuevo);

        String token = jwtService.generarAccessToken(saved);
        String refreshToken = jwtService.generarRefreshToken(saved);
        return new AuthResponseDTO(token, refreshToken, saved.getUsername(), saved.getRole());
    }

    @Override
    public AuthResponseDTO refresh(String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new IllegalArgumentException("El refresh token es requerido");
        }
        if (!jwtService.esRefreshTokenValido(refreshToken)) {
            throw new IllegalArgumentException("Refresh token invalido o expirado");
        }
        String username = jwtService.obtenerUsuario(refreshToken);
        Usuario u = usuarioRepository
                .findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));

        String token = jwtService.generarAccessToken(u);
        String nuevoRefresh = jwtService.generarRefreshToken(u);
        return new AuthResponseDTO(token, nuevoRefresh, u.getUsername(), u.getRole());
    }
}
