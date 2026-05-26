package com.smartfraud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "administradores")
public class Administrador extends Usuario
{
    @Column(nullable = false, length = 120)
    private String area;

    public Administrador() {
        super();
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
