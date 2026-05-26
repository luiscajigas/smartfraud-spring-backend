package com.smartfraud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class Cliente extends Usuario
{
    @Column(nullable = false, length = 120)
    private String nombreCompleto;

    public Cliente() {
        super();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}
