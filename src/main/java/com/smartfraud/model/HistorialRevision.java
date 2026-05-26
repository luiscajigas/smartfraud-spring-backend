package com.smartfraud.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "historial_revision")
public class HistorialRevision
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "alerta_id", nullable = false)
    private AlertaFraude alerta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "analista_id")
    private Usuario analista;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoAlerta estadoAnterior;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoAlerta estadoNuevo;

    @Column(length = 300)
    private String comentario;

    @Column(nullable = false)
    private Instant creadoEn;

    public HistorialRevision() {
    }

    @PrePersist
    void prePersist() {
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

    public AlertaFraude getAlerta() {
        return alerta;
    }

    public void setAlerta(AlertaFraude alerta) {
        this.alerta = alerta;
    }

    public Usuario getAnalista() {
        return analista;
    }

    public void setAnalista(Usuario analista) {
        this.analista = analista;
    }

    public EstadoAlerta getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(EstadoAlerta estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public EstadoAlerta getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(EstadoAlerta estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Instant getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }
}
