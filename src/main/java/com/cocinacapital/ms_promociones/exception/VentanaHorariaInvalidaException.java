package com.cocinacapital.ms_promociones.exception;

public class VentanaHorariaInvalidaException extends RuntimeException {

    public VentanaHorariaInvalidaException() {
        super("La hora de fin debe ser posterior a la hora de inicio");
    }
}
