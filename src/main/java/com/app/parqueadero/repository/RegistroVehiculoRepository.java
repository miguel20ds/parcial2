package com.app.parqueadero.repository;

import com.app.parqueadero.model.RegistroVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface RegistroVehiculoRepository extends JpaRepository<RegistroVehiculo,Long> {

    List<RegistroVehiculo> findByPlaca(String placa);

    List<RegistroVehiculo> findByHoraSalidaIsNull();
}
