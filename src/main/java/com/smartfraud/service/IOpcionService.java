package com.smartfraud.service;

import com.smartfraud.dto.OpcionMenuDTO;
import com.smartfraud.model.Role;
import java.util.List;

public interface IOpcionService {
    List<OpcionMenuDTO> obtenerMenu(Role role);
}
