package com.cocinacapital.ms_promociones.exception;

import com.cocinacapital.ms_promociones.dto.ErrorDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDto> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.badRequest().body(new ErrorDto(400, "Datos inválidos", errores));
    }

    @ExceptionHandler(VentanaHorariaInvalidaException.class)
    public ResponseEntity<ErrorDto> manejarVentanaHoraria(VentanaHorariaInvalidaException ex) {
        return ResponseEntity.badRequest().body(new ErrorDto(400, ex.getMessage(), null));
    }

    @ExceptionHandler(PromocionNoEncontradaException.class)
    public ResponseEntity<ErrorDto> manejarNoEncontrada(PromocionNoEncontradaException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto(404, ex.getMessage(), null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDto> manejarError(Exception ex) {
        log.error("Error no controlado", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorDto(500, "Ocurrió un error inesperado", null));
    }
}
