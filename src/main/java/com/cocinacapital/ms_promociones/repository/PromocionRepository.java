package com.cocinacapital.ms_promociones.repository;

import com.cocinacapital.ms_promociones.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {

    List<Promocion> findByActivaTrue();
}
