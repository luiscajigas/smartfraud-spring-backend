package com.smartfraud.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "opciones")
public class Opcion
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 200)
    private String ruta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "padre_opcion_id")
    private Opcion padre;

    @OneToMany(mappedBy = "padre")
    private List<Opcion> hijos = new ArrayList<>();

    public Opcion() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public Opcion getPadre() {
        return padre;
    }

    public void setPadre(Opcion padre) {
        this.padre = padre;
    }

    public List<Opcion> getHijos() {
        return hijos;
    }

    public void setHijos(List<Opcion> hijos) {
        this.hijos = hijos;
    }
}
