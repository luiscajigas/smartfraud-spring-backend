package com.smartfraud.repository;

import com.smartfraud.model.AlertaFraude;
import com.smartfraud.model.EstadoAlerta;
import com.smartfraud.model.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AlertaFraudeRepository extends JpaRepository<AlertaFraude, Long> {
    List<AlertaFraude> findByEstadoOrderByCreadoEnDesc(EstadoAlerta estado);

    @Query("""
            select a from AlertaFraude a
            join a.transaccion t
            where t.usuario = :usuario
            order by a.creadoEn desc
            """)
    List<AlertaFraude> findByUsuario(@Param("usuario") Usuario usuario);
}
