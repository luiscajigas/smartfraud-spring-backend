package com.smartfraud.service;

import com.smartfraud.dto.TransaccionCrearDTO;
import com.smartfraud.dto.TransaccionDTO;
import com.smartfraud.model.Transaccion;
import com.smartfraud.model.Usuario;
import com.smartfraud.repository.TransaccionRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class TransaccionService implements ITransaccionService {
    @Autowired
    private TransaccionRepository transaccionRepository;

    @Autowired
    private IFraudeService fraudeService;

    @Override
    public TransaccionDTO crear(TransaccionCrearDTO request) {
        if (request == null) {
            throw new IllegalArgumentException("La solicitud es requerida");
        }
        if (request.getMonto() == null) {
            throw new IllegalArgumentException("El monto es requerido");
        }
        if (request.getMoneda() == null || request.getMoneda().isBlank()) {
            throw new IllegalArgumentException("La moneda es requerida");
        }
        if (request.getComercio() == null || request.getComercio().isBlank()) {
            throw new IllegalArgumentException("El comercio es requerido");
        }
        if (request.getUbicacion() == null || request.getUbicacion().isBlank()) {
            throw new IllegalArgumentException("La ubicación es requerida");
        }

        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Transaccion t = new Transaccion();
        t.setUsuario(usuario);
        t.setMonto(request.getMonto());
        t.setMoneda(request.getMoneda());
        t.setComercio(request.getComercio());
        t.setUbicacion(request.getUbicacion());

        Transaccion saved = transaccionRepository.save(t);
        fraudeService.evaluarYGenerarAlertas(saved);

        return toDTO(saved);
    }

    @Override
    public List<TransaccionDTO> listarMias() {
        Usuario usuario = (Usuario) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return transaccionRepository.findByUsuarioOrderByFechaHoraDesc(usuario).stream().map(this::toDTO).toList();
    }

    @Override
    public List<TransaccionDTO> listarTodas() {
        return transaccionRepository.findAll().stream().map(this::toDTO).toList();
    }

    private TransaccionDTO toDTO(Transaccion t) {
        return new TransaccionDTO(
                t.getId(),
                t.getMonto(),
                t.getMoneda(),
                t.getComercio(),
                t.getUbicacion(),
                t.getFechaHora()
        );
    }
}
