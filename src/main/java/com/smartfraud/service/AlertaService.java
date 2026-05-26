package com.smartfraud.service;

import com.smartfraud.dto.AlertaActualizarEstadoDTO;
import com.smartfraud.dto.AlertaDTO;
import com.smartfraud.dto.HistorialRevisionDTO;
import com.smartfraud.model.AlertaFraude;
import com.smartfraud.model.EstadoAlerta;
import com.smartfraud.model.HistorialRevision;
import com.smartfraud.model.Usuario;
import com.smartfraud.repository.AlertaFraudeRepository;
import com.smartfraud.repository.HistorialRevisionRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlertaService implements IAlertaService {
    @Autowired
    private AlertaFraudeRepository alertaFraudeRepository;

    @Autowired
    private HistorialRevisionRepository historialRevisionRepository;

    @Override
    public List<AlertaDTO> listarTodas() {
        return alertaFraudeRepository.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public List<AlertaDTO> listarMias() {
        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return alertaFraudeRepository.findByUsuario(usuario).stream().map(this::toDTO).toList();
    }

    @Override
    @Transactional
    public AlertaDTO actualizarEstado(Long alertaId, AlertaActualizarEstadoDTO request) {
        if (alertaId == null) {
            throw new IllegalArgumentException("El id de la alerta es requerido");
        }
        if (request == null) {
            throw new IllegalArgumentException("La solicitud es requerida");
        }
        if (request.getNuevoEstado() == null) {
            throw new IllegalArgumentException("El nuevo estado es requerido");
        }

        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        AlertaFraude alerta = alertaFraudeRepository.findById(alertaId)
                .orElseThrow(() -> new IllegalArgumentException("Alerta no existe"));

        EstadoAlerta anterior = alerta.getEstado();
        alerta.setEstado(request.getNuevoEstado());
        AlertaFraude saved = alertaFraudeRepository.save(alerta);

        HistorialRevision h = new HistorialRevision();
        h.setAlerta(saved);
        h.setAnalista(usuario);
        h.setEstadoAnterior(anterior);
        h.setEstadoNuevo(request.getNuevoEstado());
        h.setComentario(request.getComentario());
        historialRevisionRepository.save(h);

        return toDTO(saved);
    }

    @Override
    public List<HistorialRevisionDTO> historial(Long alertaId) {
        if (alertaId == null) {
            throw new IllegalArgumentException("El id de la alerta es requerido");
        }
        AlertaFraude alerta = alertaFraudeRepository.findById(alertaId)
                .orElseThrow(() -> new IllegalArgumentException("Alerta no existe"));
        return historialRevisionRepository.findByAlertaOrderByCreadoEnDesc(alerta).stream()
                .map(h -> new HistorialRevisionDTO(
                        h.getId(),
                        h.getEstadoAnterior(),
                        h.getEstadoNuevo(),
                        h.getComentario(),
                        h.getAnalista() == null ? null : h.getAnalista().getUsername(),
                        h.getCreadoEn()))
                .toList();
    }

    private AlertaDTO toDTO(AlertaFraude a) {
        return new AlertaDTO(
                a.getId(),
                a.getTransaccion().getId(),
                a.getEstado(),
                a.getRiesgo(),
                a.getRegla(),
                a.getMensaje(),
                a.getCreadoEn());
    }
}
