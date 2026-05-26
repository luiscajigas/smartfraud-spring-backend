package com.smartfraud.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DashboardDTO {
    private long totalTransacciones;
    private long totalAlertas;
    private long alertasPendientes;
}
