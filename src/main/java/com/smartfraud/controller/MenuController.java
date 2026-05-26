package com.smartfraud.controller;

import com.smartfraud.dto.OpcionMenuDTO;
import com.smartfraud.model.Usuario;
import com.smartfraud.service.IOpcionService;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/menu")
public class MenuController
{
    private final IOpcionService opcionService;

    public MenuController(IOpcionService opcionService) {
        this.opcionService = opcionService;
    }

    @PreAuthorize("hasAnyRole('CLIENTE','ADMIN','ANALISTA')")
    @GetMapping
    public List<OpcionMenuDTO> menu() {
        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return opcionService.obtenerMenu(usuario.getRole());
    }
}
