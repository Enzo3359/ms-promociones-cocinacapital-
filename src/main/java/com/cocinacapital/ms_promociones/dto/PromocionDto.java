package com.cocinacapital.ms_promociones.dto;

import com.cocinacapital.ms_promociones.model.DiaSemana;

import java.math.BigDecimal;
import java.time.LocalTime;

public record PromocionDto(
        Long id,
        String comercio,
        String direccion,
        Double latitud,
        Double longitud,
        BigDecimal consumoPromedioPorPersona,
        DiaSemana diaSemana,
        LocalTime horaInicio,
        LocalTime horaFin,
        BigDecimal porcentajeDescuento,
        boolean activa
) {
}
