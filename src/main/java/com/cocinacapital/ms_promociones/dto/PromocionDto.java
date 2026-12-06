package com.cocinacapital.ms_promociones.dto;

import com.cocinacapital.ms_promociones.model.DiaSemana;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromocionDto {
    private Long id;
    private String comercio;
    private String direccion;
    private Double latitud;
    private Double longitud;
    private BigDecimal consumoPromedioPorPersona;
    private DiaSemana diaSemana;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private BigDecimal porcentajeDescuento;
    private boolean activa;
}
