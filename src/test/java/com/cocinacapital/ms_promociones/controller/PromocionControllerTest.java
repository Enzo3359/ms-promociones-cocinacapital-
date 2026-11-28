package com.cocinacapital.ms_promociones.controller;

import com.cocinacapital.ms_promociones.dto.PromocionDto;
import com.cocinacapital.ms_promociones.dto.PromocionRequest;
import com.cocinacapital.ms_promociones.model.DiaSemana;
import com.cocinacapital.ms_promociones.service.PromocionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PromocionControllerTest {

    @Mock
    private PromocionService promocionService;

    @InjectMocks
    private PromocionController promocionController;

    private PromocionDto dtoEjemplo() {
        return new PromocionDto(
                1L, "Sushi Kaizen", "Providencia 456", -33.42, -70.61,
                new BigDecimal("15000"), DiaSemana.VIERNES,
                LocalTime.of(19, 0), LocalTime.of(23, 0), new BigDecimal("20"), true
        );
    }

    @Test
    void listar_retorna200ConLaListaDelServicio() {
        when(promocionService.listarActivas()).thenReturn(List.of(dtoEjemplo()));

        ResponseEntity<List<PromocionDto>> respuesta = promocionController.listar();

        assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
        assertThat(respuesta.getBody()).containsExactly(dtoEjemplo());
    }

    @Test
    void obtener_retorna200ConElDtoDelServicio() {
        when(promocionService.obtenerPorId(1L)).thenReturn(dtoEjemplo());

        ResponseEntity<PromocionDto> respuesta = promocionController.obtener(1L);

        assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
        assertThat(respuesta.getBody()).isEqualTo(dtoEjemplo());
    }

    @Test
    void crear_retorna201ConElDtoDelServicio() {
        PromocionRequest request = new PromocionRequest(
                "Sushi Kaizen", "Providencia 456", -33.42, -70.61,
                new BigDecimal("15000"), DiaSemana.VIERNES,
                LocalTime.of(19, 0), LocalTime.of(23, 0), new BigDecimal("20")
        );
        when(promocionService.crear(request)).thenReturn(dtoEjemplo());

        ResponseEntity<PromocionDto> respuesta = promocionController.crear(request);

        assertThat(respuesta.getStatusCode().value()).isEqualTo(201);
        assertThat(respuesta.getBody()).isEqualTo(dtoEjemplo());
    }

    @Test
    void actualizar_retorna200ConElDtoDelServicio() {
        PromocionRequest request = new PromocionRequest(
                "Sushi Kaizen", "Providencia 456", -33.42, -70.61,
                new BigDecimal("15000"), DiaSemana.VIERNES,
                LocalTime.of(19, 0), LocalTime.of(23, 0), new BigDecimal("20")
        );
        when(promocionService.actualizar(1L, request)).thenReturn(dtoEjemplo());

        ResponseEntity<PromocionDto> respuesta = promocionController.actualizar(1L, request);

        assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
        assertThat(respuesta.getBody()).isEqualTo(dtoEjemplo());
    }

    @Test
    void eliminar_retorna204() {
        ResponseEntity<Void> respuesta = promocionController.eliminar(1L);

        assertThat(respuesta.getStatusCode().value()).isEqualTo(204);
        verify(promocionService).eliminar(1L);
    }
}
