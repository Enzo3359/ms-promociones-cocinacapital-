package com.cocinacapital.ms_promociones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalTime;

@Entity
@Table(name = "promocion")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Promocion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String comercio;

    @Column(nullable = false, length = 200)
    private String direccion;

    @Column(nullable = false)
    private Double latitud;

    @Column(nullable = false)
    private Double longitud;

    @Column(nullable = false)
    private BigDecimal consumoPromedioPorPersona;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DiaSemana diaSemana;

    @Column(nullable = false)
    private LocalTime horaInicio;

    @Column(nullable = false)
    private LocalTime horaFin;

    @Column(nullable = false)
    private BigDecimal porcentajeDescuento;

    @Column(nullable = false)
    private boolean activa = true;

    public Promocion(
            String comercio,
            String direccion,
            Double latitud,
            Double longitud,
            BigDecimal consumoPromedioPorPersona,
            DiaSemana diaSemana,
            LocalTime horaInicio,
            LocalTime horaFin,
            BigDecimal porcentajeDescuento
    ) {
        this.comercio = comercio;
        this.direccion = direccion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.consumoPromedioPorPersona = consumoPromedioPorPersona;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.porcentajeDescuento = porcentajeDescuento;
        this.activa = true;
    }

    public void actualizar(
            String comercio,
            String direccion,
            Double latitud,
            Double longitud,
            BigDecimal consumoPromedioPorPersona,
            DiaSemana diaSemana,
            LocalTime horaInicio,
            LocalTime horaFin,
            BigDecimal porcentajeDescuento
    ) {
        this.comercio = comercio;
        this.direccion = direccion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.consumoPromedioPorPersona = consumoPromedioPorPersona;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public void desactivar() {
        this.activa = false;
    }
}
