package com.smartfraud.service;

import com.smartfraud.dto.UsuarioDTO;
import com.smartfraud.dto.UsuarioUpdateDTO;
import com.smartfraud.model.Usuario;
import com.smartfraud.repository.UsuarioRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements IUsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public List<UsuarioDTO> listar() {
        return usuarioRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public UsuarioDTO actualizar(Long id, UsuarioUpdateDTO request) {
        if (id == null) {
            throw new IllegalArgumentException("El id del usuario es requerido");
        }
        if (request == null) {
            throw new IllegalArgumentException("La solicitud es requerida");
        }
        if (request.getEmail() == null || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("El correo es requerido");
        }
        if (request.getDireccion() == null || request.getDireccion().isBlank()) {
            throw new IllegalArgumentException("La dirección es requerida");
        }
        if (request.getTelefono() == null || request.getTelefono().isBlank()) {
            throw new IllegalArgumentException("El teléfono es requerido");
        }

        Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));
        u.setEmail(request.getEmail());
        u.setDireccion(request.getDireccion());
        u.setTelefono(request.getTelefono());
        Usuario saved = usuarioRepository.save(u);
        return toDTO(saved);
    }

    @Override
    public void eliminar(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id del usuario es requerido");
        }
        Usuario u = usuarioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));
        usuarioRepository.delete(u);
    }

    private UsuarioDTO toDTO(Usuario u) {
        return new UsuarioDTO(
                u.getId(),
                u.getUsername(),
                u.getRole(),
                u.getEmail(),
                u.getDireccion(),
                u.getTelefono()
        );
    }
}
