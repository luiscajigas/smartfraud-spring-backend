package com.smartfraud.repository;

import com.smartfraud.model.Transaccion;
import com.smartfraud.model.Usuario;
import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
    List<Transaccion> findByUsuarioOrderByFechaHoraDesc(Usuario usuario);
    long countByUsuarioAndFechaHoraAfter(Usuario usuario, Instant after);
}
