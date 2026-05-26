package com.smartfraud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "analistas")
public class Analista extends Usuario
{
    @Column(nullable = false, length = 120)
    private String area;

    public Analista() {
        super();
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
