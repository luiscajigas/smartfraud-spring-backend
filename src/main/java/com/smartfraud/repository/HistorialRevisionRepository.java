package com.smartfraud.repository;

import com.smartfraud.model.AlertaFraude;
import com.smartfraud.model.HistorialRevision;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistorialRevisionRepository extends JpaRepository<HistorialRevision, Long> {
    List<HistorialRevision> findByAlertaOrderByCreadoEnDesc(AlertaFraude alerta);
}
