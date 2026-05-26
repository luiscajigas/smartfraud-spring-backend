package com.smartfraud.controller;

import com.smartfraud.dto.AlertaActualizarEstadoDTO;
import com.smartfraud.dto.AlertaDTO;
import com.smartfraud.dto.HistorialRevisionDTO;
import com.smartfraud.service.IAlertaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alertas")
public class AlertaController {
    private final IAlertaService alertaService;

    public AlertaController(IAlertaService alertaService) {
        this.alertaService = alertaService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALISTA')")
    @GetMapping
    public List<AlertaDTO> listarTodas() {
        return alertaService.listarTodas();
    }

    @PreAuthorize("hasRole('CLIENTE')")
    @GetMapping("/mias")
    public List<AlertaDTO> listarMias() {
        return alertaService.listarMias();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALISTA')")
    @PutMapping("/{id}/estado")
    public AlertaDTO actualizarEstado(@PathVariable Long id, @Valid @RequestBody AlertaActualizarEstadoDTO request) {
        return alertaService.actualizarEstado(id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALISTA','CLIENTE')")
    @GetMapping("/{id}/historial")
    public List<HistorialRevisionDTO> historial(@PathVariable Long id) {
        return alertaService.historial(id);
    }
}
