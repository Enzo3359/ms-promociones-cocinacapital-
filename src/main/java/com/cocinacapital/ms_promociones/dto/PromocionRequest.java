package com.cocinacapital.ms_promociones.dto;

import com.cocinacapital.ms_promociones.model.DiaSemana;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalTime;

public record PromocionRequest(
        @NotBlank String comercio,
        @NotBlank String direccion,
        @NotNull Double latitud,
        @NotNull Double longitud,
        @NotNull @Positive BigDecimal consumoPromedioPorPersona,
        @NotNull DiaSemana diaSemana,
        @NotNull LocalTime horaInicio,
        @NotNull LocalTime horaFin,
        @NotNull @DecimalMin("0") @DecimalMax("100") BigDecimal porcentajeDescuento
) {
}
