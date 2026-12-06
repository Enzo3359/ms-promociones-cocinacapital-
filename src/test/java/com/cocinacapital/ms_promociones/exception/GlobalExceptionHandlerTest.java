package com.cocinacapital.ms_promociones.exception;

import com.cocinacapital.ms_promociones.dto.ErrorDto;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void manejarValidacion_retorna400ConErroresPorCampo() {
        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "promocionRequest");
        bindingResult.addError(new FieldError("promocionRequest", "porcentajeDescuento", "Debe estar entre 0 y 100"));

        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(mock(MethodParameter.class), bindingResult);

        ResponseEntity<ErrorDto> respuesta = handler.manejarValidacion(ex);

        assertThat(respuesta.getStatusCode().value()).isEqualTo(400);
        assertThat(respuesta.getBody()).isNotNull();
        assertThat(respuesta.getBody().getErrores()).containsEntry("porcentajeDescuento", "Debe estar entre 0 y 100");
    }

    @Test
    void manejarVentanaHoraria_retorna400ConMensaje() {
        ResponseEntity<ErrorDto> respuesta =
                handler.manejarVentanaHoraria(new VentanaHorariaInvalidaException());

        assertThat(respuesta.getStatusCode().value()).isEqualTo(400);
        assertThat(respuesta.getBody()).isNotNull();
        assertThat(respuesta.getBody().getMensaje()).isEqualTo("La hora de fin debe ser posterior a la hora de inicio");
    }

    @Test
    void manejarNoEncontrada_retorna404ConMensaje() {
        ResponseEntity<ErrorDto> respuesta =
                handler.manejarNoEncontrada(new PromocionNoEncontradaException(99L));

        assertThat(respuesta.getStatusCode().value()).isEqualTo(404);
        assertThat(respuesta.getBody()).isNotNull();
        assertThat(respuesta.getBody().getMensaje()).contains("99");
    }
}
