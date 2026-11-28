package com.cocinacapital.ms_promociones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalTime;

@Entity
@Table(name = "promocion")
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

    protected Promocion() {
    }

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

    public Long getId() {
        return id;
    }

    public String getComercio() {
        return comercio;
    }

    public String getDireccion() {
        return direccion;
    }

    public Double getLatitud() {
        return latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public BigDecimal getConsumoPromedioPorPersona() {
        return consumoPromedioPorPersona;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public BigDecimal getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public boolean isActiva() {
        return activa;
    }
}
