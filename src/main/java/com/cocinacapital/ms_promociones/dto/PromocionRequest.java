package com.cocinacapital.ms_promociones.dto;

import com.cocinacapital.ms_promociones.model.DiaSemana;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromocionRequest {

    @NotBlank
    private String comercio;

    @NotBlank
    private String direccion;

    @NotNull
    private Double latitud;

    @NotNull
    private Double longitud;

    @NotNull
    @Positive
    private BigDecimal consumoPromedioPorPersona;

    @NotNull
    private DiaSemana diaSemana;

    @NotNull
    private LocalTime horaInicio;

    @NotNull
    private LocalTime horaFin;

    @NotNull
    @DecimalMin("0")
    @DecimalMax("100")
    private BigDecimal porcentajeDescuento;
}
