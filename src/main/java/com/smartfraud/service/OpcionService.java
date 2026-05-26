package com.smartfraud.service;

import com.smartfraud.dto.OpcionMenuDTO;
import com.smartfraud.model.Opcion;
import com.smartfraud.model.Role;
import com.smartfraud.repository.OpcionRepository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OpcionService implements IOpcionService
{
    @Autowired
    private OpcionRepository opcionRepository;

    @Override
    public List<OpcionMenuDTO> obtenerMenu(Role role) {
        if (role == null) {
            throw new IllegalArgumentException("El rol es requerido");
        }

        List<OpcionMenuDTO> roots = construirArbol();
        return filtrarPorRol(roots, role);
    }

    private List<OpcionMenuDTO> construirArbol() {
        List<Opcion> opciones = opcionRepository.findAll();

        Map<Long, OpcionMenuDTO> map = new HashMap<>();
        for (Opcion o : opciones) {
            map.put(o.getId(), new OpcionMenuDTO(o.getId(), o.getNombre(), o.getRuta()));
        }

        List<OpcionMenuDTO> roots = new ArrayList<>();
        for (Opcion o : opciones) {
            OpcionMenuDTO dto = map.get(o.getId());
            if (o.getPadre() == null) {
                roots.add(dto);
            } else {
                Long parentId = o.getPadre().getId();
                OpcionMenuDTO parent = map.get(parentId);
                if (parent != null) {
                    parent.getHijos().add(dto);
                }
            }
        }
        return roots;
    }

    private List<OpcionMenuDTO> filtrarPorRol(List<OpcionMenuDTO> items, Role role) {
        List<OpcionMenuDTO> result = new ArrayList<>();

        for (OpcionMenuDTO item : items) {
            if (!esVisible(item, role)) {
                continue;
            }

            OpcionMenuDTO copy = new OpcionMenuDTO(item.getId(), item.getNombre(), item.getRuta());
            copy.setHijos(filtrarPorRol(item.getHijos(), role));

            if (copy.getRuta() == null && copy.getHijos().isEmpty()) {
                continue;
            }
            result.add(copy);
        }

        return result;
    }

    private boolean esVisible(OpcionMenuDTO item, Role role) {
        if (role == Role.ADMIN) {
            return true;
        }

        String ruta = item.getRuta();
        if (ruta == null) {
            return true;
        }

        if (role == Role.ANALISTA) {
            return !ruta.startsWith("/usuarios");
        }

        if (role == Role.CLIENTE) {
            if (ruta.startsWith("/usuarios")) {
                return false;
            }
            if (ruta.startsWith("/estadisticas")) {
                return false;
            }
            return true;
        }

        return true;
    }
}
