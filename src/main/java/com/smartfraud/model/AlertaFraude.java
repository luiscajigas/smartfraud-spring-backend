package com.smartfraud.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "alertas_fraude")
public class AlertaFraude
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "transaccion_id", nullable = false)
    private Transaccion transaccion;

    @OneToMany(mappedBy = "alerta", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private List<HistorialRevision> historial = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoAlerta estado;

    @Column(nullable = false)
    private int riesgo;

    @Column(nullable = false, length = 80)
    private String regla;

    @Column(nullable = false, length = 200)
    private String mensaje;

    @Column(nullable = false)
    private Instant creadoEn;

    public AlertaFraude() {
    }

    @PrePersist
    void prePersist() {
        if (estado == null) {
            estado = EstadoAlerta.PENDIENTE;
        }
        if (creadoEn == null) {
            creadoEn = Instant.now();
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Transaccion getTransaccion() {
        return transaccion;
    }

    public void setTransaccion(Transaccion transaccion) {
        this.transaccion = transaccion;
    }

    public List<HistorialRevision> getHistorial() {
        return historial;
    }

    public void setHistorial(List<HistorialRevision> historial) {
        this.historial = historial;
    }

    public EstadoAlerta getEstado() {
        return estado;
    }

    public void setEstado(EstadoAlerta estado) {
        this.estado = estado;
    }

    public int getRiesgo() {
        return riesgo;
    }

    public void setRiesgo(int riesgo) {
        this.riesgo = riesgo;
    }

    public String getRegla() {
        return regla;
    }

    public void setRegla(String regla) {
        this.regla = regla;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Instant getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }
}
