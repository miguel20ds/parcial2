package com.app.parqueadero.repository;

import com.app.parqueadero.model.TipoVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface TipoVehiculoRepository extends JpaRepository<TipoVehiculo, Long> {

}
