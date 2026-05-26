package com.smartfraud.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransaccionCrearDTO {
    @NotNull
    @DecimalMin("0.01")
    private BigDecimal monto;

    @NotBlank
    @Size(min = 3, max = 3)
    private String moneda;

    @NotBlank
    @Size(max = 120)
    private String comercio;

    @NotBlank
    @Size(max = 80)
    @Pattern(regexp = "^[\\p{L}\\s.,'-]+$", message = "La ubicación no debe contener números")
    private String ubicacion;
}
