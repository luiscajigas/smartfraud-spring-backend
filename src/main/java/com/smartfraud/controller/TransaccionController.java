package com.smartfraud.controller;

import com.smartfraud.dto.TransaccionCrearDTO;
import com.smartfraud.dto.TransaccionDTO;
import com.smartfraud.service.ITransaccionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {
    private final ITransaccionService transaccionService;

    public TransaccionController(ITransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    @PreAuthorize("hasAnyRole('CLIENTE','ADMIN','ANALISTA')")
    @PostMapping
    public TransaccionDTO crear(@Valid @RequestBody TransaccionCrearDTO request) {
        return transaccionService.crear(request);
    }

    @PreAuthorize("hasRole('CLIENTE')")
    @GetMapping("/mias")
    public List<TransaccionDTO> listarMias() {
        return transaccionService.listarMias();
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALISTA')")
    @GetMapping
    public List<TransaccionDTO> listarTodas() {
        return transaccionService.listarTodas();
    }
}
