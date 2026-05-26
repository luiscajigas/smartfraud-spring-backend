package com.smartfraud.service;

import com.smartfraud.dto.UsuarioDTO;
import com.smartfraud.dto.UsuarioUpdateDTO;
import java.util.List;

public interface IUsuarioService {
    List<UsuarioDTO> listar();
    UsuarioDTO actualizar(Long id, UsuarioUpdateDTO request);
    void eliminar(Long id);
}
