package com.smartfraud.dto;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransaccionDTO {
    private Long id;
    private BigDecimal monto;
    private String moneda;
    private String comercio;
    private String ubicacion;
    private Instant fechaHora;
}
