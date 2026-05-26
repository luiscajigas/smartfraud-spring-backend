package com.smartfraud.service;

import com.smartfraud.dto.DashboardDTO;
import com.smartfraud.model.EstadoAlerta;
import com.smartfraud.repository.AlertaFraudeRepository;
import com.smartfraud.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService implements IDashboardService {
    @Autowired
    private TransaccionRepository transaccionRepository;

    @Autowired
    private AlertaFraudeRepository alertaFraudeRepository;

    @Override
    public DashboardDTO stats() {
        long totalTransacciones = transaccionRepository.count();
        long totalAlertas = alertaFraudeRepository.count();
        long pendientes = alertaFraudeRepository.findByEstadoOrderByCreadoEnDesc(EstadoAlerta.PENDIENTE).size();
        return new DashboardDTO(totalTransacciones, totalAlertas, pendientes);
    }
}
