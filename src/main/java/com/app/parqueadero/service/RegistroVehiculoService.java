package com.app.parqueadero.service;

import com.app.parqueadero.model.RegistroVehiculo;
import com.app.parqueadero.repository.RegistroVehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service

public class RegistroVehiculoService {

    @Autowired
    private RegistroVehiculoRepository registroVehiculoRepository;

    public List<RegistroVehiculo> listarTodos() {
        return registroVehiculoRepository.findAll();
    }

    public Optional<RegistroVehiculo> buscarPorId(Long id) {
        return registroVehiculoRepository.findById(id);
    }

    public RegistroVehiculo registrarEntrada(RegistroVehiculo registro) {
        registro.setHoraEntrada(LocalDateTime.now()); // Se asigna automáticamente
        registro.setHoraSalida(null); // Aún no ha salido
        return registroVehiculoRepository.save(registro);
    }

    public RegistroVehiculo registrarSalida(Long id) {
        RegistroVehiculo registro = registroVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        registro.setHoraSalida(LocalDateTime.now());
        return registroVehiculoRepository.save(registro);
    }

    public RegistroVehiculo actualizarUbicacion(Long id, String nuevaUbicacion) {
        RegistroVehiculo registro = registroVehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        registro.setUbicacion(nuevaUbicacion);
        return registroVehiculoRepository.save(registro);
    }

    public void eliminar(Long id) {
        registroVehiculoRepository.deleteById(id);
    }

    public List<RegistroVehiculo> listarVehiculosActivos() {
        return registroVehiculoRepository.findByHoraSalidaIsNull();
    }
}
