package com.parking.app.repository;

import com.parking.app.model.Ingreso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IngresoRepository extends JpaRepository<Ingreso,Long> {

    Optional<Ingreso> findByPlacaAndEstado(String placa, String estado);
}
