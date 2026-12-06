package com.cocinacapital.ms_promociones.service;

import com.cocinacapital.ms_promociones.dto.PromocionDto;
import com.cocinacapital.ms_promociones.dto.PromocionRequest;
import com.cocinacapital.ms_promociones.exception.PromocionNoEncontradaException;
import com.cocinacapital.ms_promociones.exception.VentanaHorariaInvalidaException;
import com.cocinacapital.ms_promociones.model.DiaSemana;
import com.cocinacapital.ms_promociones.model.Promocion;
import com.cocinacapital.ms_promociones.repository.PromocionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PromocionServiceTest {

    @Mock
    private PromocionRepository promocionRepository;

    @InjectMocks
    private PromocionService promocionService;

    private PromocionRequest requestValido() {
        return new PromocionRequest(
                "Sushi Kaizen", "Providencia 456", -33.42, -70.61,
                new BigDecimal("15000"), DiaSemana.VIERNES,
                LocalTime.of(19, 0), LocalTime.of(23, 0), new BigDecimal("20")
        );
    }

    private Promocion promocionExistente() {
        return new Promocion(
                "Viejo", "Vieja 1", 0.0, 0.0,
                new BigDecimal("10000"), DiaSemana.LUNES,
                LocalTime.of(10, 0), LocalTime.of(12, 0), new BigDecimal("10")
        );
    }

    @Test
    void crear_guardaPromocion_cuandoVentanaHorariaValida() {
        when(promocionRepository.save(any(Promocion.class))).thenAnswer(inv -> inv.getArgument(0));

        PromocionDto dto = promocionService.crear(requestValido());

        assertThat(dto.getComercio()).isEqualTo("Sushi Kaizen");
        assertThat(dto.isActiva()).isTrue();
        verify(promocionRepository).save(any(Promocion.class));
    }

    @Test
    void crear_lanzaExcepcion_cuandoHoraFinNoEsPosteriorAHoraInicio() {
        PromocionRequest request = new PromocionRequest(
                "Malo", "Mala 1", 0.0, 0.0, new BigDecimal("10000"), DiaSemana.LUNES,
                LocalTime.of(20, 0), LocalTime.of(10, 0), new BigDecimal("10")
        );

        assertThatThrownBy(() -> promocionService.crear(request))
                .isInstanceOf(VentanaHorariaInvalidaException.class);

        verify(promocionRepository, never()).save(any());
    }

    @Test
    void crear_lanzaExcepcion_cuandoHoraFinEsIgualAHoraInicio() {
        PromocionRequest request = new PromocionRequest(
                "Malo", "Mala 1", 0.0, 0.0, new BigDecimal("10000"), DiaSemana.LUNES,
                LocalTime.of(10, 0), LocalTime.of(10, 0), new BigDecimal("10")
        );

        assertThatThrownBy(() -> promocionService.crear(request))
                .isInstanceOf(VentanaHorariaInvalidaException.class);
    }

    @Test
    void actualizar_modificaPromocionExistente_cuandoVentanaHorariaValida() {
        Promocion existente = promocionExistente();
        when(promocionRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(promocionRepository.save(any(Promocion.class))).thenAnswer(inv -> inv.getArgument(0));

        PromocionDto dto = promocionService.actualizar(1L, requestValido());

        assertThat(dto.getComercio()).isEqualTo("Sushi Kaizen");
        assertThat(dto.getPorcentajeDescuento()).isEqualTo(new BigDecimal("20"));
    }

    @Test
    void actualizar_lanzaExcepcion_cuandoNoExiste() {
        when(promocionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> promocionService.actualizar(99L, requestValido()))
                .isInstanceOf(PromocionNoEncontradaException.class);
    }

    @Test
    void eliminar_desactivaEnVezDeBorrarFisicamente() {
        Promocion existente = promocionExistente();
        when(promocionRepository.findById(1L)).thenReturn(Optional.of(existente));

        promocionService.eliminar(1L);

        assertThat(existente.isActiva()).isFalse();
        verify(promocionRepository).save(existente);
    }

    @Test
    void obtenerPorId_lanzaExcepcion_cuandoNoExiste() {
        when(promocionRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> promocionService.obtenerPorId(99L))
                .isInstanceOf(PromocionNoEncontradaException.class);
    }

    @Test
    void listarActivas_delegaEnRepositoryYMapeaADto() {
        when(promocionRepository.findByActivaTrue()).thenReturn(List.of(promocionExistente()));

        List<PromocionDto> resultado = promocionService.listarActivas();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getComercio()).isEqualTo("Viejo");
    }
}
