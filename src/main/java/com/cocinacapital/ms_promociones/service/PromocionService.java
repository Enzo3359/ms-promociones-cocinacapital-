package com.cocinacapital.ms_promociones.service;

import com.cocinacapital.ms_promociones.dto.PromocionDto;
import com.cocinacapital.ms_promociones.dto.PromocionRequest;
import com.cocinacapital.ms_promociones.exception.PromocionNoEncontradaException;
import com.cocinacapital.ms_promociones.exception.VentanaHorariaInvalidaException;
import com.cocinacapital.ms_promociones.model.Promocion;
import com.cocinacapital.ms_promociones.repository.PromocionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PromocionService {

    private final PromocionRepository promocionRepository;

    public PromocionService(PromocionRepository promocionRepository) {
        this.promocionRepository = promocionRepository;
    }

    public List<PromocionDto> listarActivas() {
        return promocionRepository.findByActivaTrue().stream()
                .map(this::construirDto)
                .toList();
    }

    public PromocionDto obtenerPorId(Long id) {
        return construirDto(buscarOLanzar(id));
    }

    public PromocionDto crear(PromocionRequest request) {
        validarVentanaHoraria(request);
        Promocion promocion = new Promocion(
                request.comercio(),
                request.direccion(),
                request.latitud(),
                request.longitud(),
                request.consumoPromedioPorPersona(),
                request.diaSemana(),
                request.horaInicio(),
                request.horaFin(),
                request.porcentajeDescuento()
        );
        return construirDto(promocionRepository.save(promocion));
    }

    public PromocionDto actualizar(Long id, PromocionRequest request) {
        validarVentanaHoraria(request);
        Promocion promocion = buscarOLanzar(id);
        promocion.actualizar(
                request.comercio(),
                request.direccion(),
                request.latitud(),
                request.longitud(),
                request.consumoPromedioPorPersona(),
                request.diaSemana(),
                request.horaInicio(),
                request.horaFin(),
                request.porcentajeDescuento()
        );
        return construirDto(promocionRepository.save(promocion));
    }

    public void eliminar(Long id) {
        Promocion promocion = buscarOLanzar(id);
        promocion.desactivar();
        promocionRepository.save(promocion);
    }

    private Promocion buscarOLanzar(Long id) {
        return promocionRepository.findById(id)
                .orElseThrow(() -> new PromocionNoEncontradaException(id));
    }

    private void validarVentanaHoraria(PromocionRequest request) {
        if (!request.horaFin().isAfter(request.horaInicio())) {
            throw new VentanaHorariaInvalidaException();
        }
    }

    private PromocionDto construirDto(Promocion promocion) {
        return new PromocionDto(
                promocion.getId(),
                promocion.getComercio(),
                promocion.getDireccion(),
                promocion.getLatitud(),
                promocion.getLongitud(),
                promocion.getConsumoPromedioPorPersona(),
                promocion.getDiaSemana(),
                promocion.getHoraInicio(),
                promocion.getHoraFin(),
                promocion.getPorcentajeDescuento(),
                promocion.isActiva()
        );
    }
}
