package com.smartfraud.service;

import com.smartfraud.dto.AlertaActualizarEstadoDTO;
import com.smartfraud.dto.AlertaDTO;
import com.smartfraud.dto.HistorialRevisionDTO;
import java.util.List;

public interface IAlertaService {
    List<AlertaDTO> listarTodas();
    List<AlertaDTO> listarMias();
    AlertaDTO actualizarEstado(Long alertaId, AlertaActualizarEstadoDTO request);
    List<HistorialRevisionDTO> historial(Long alertaId);
}
