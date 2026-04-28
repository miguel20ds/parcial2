package com.app.parqueadero.config;

import com.app.parqueadero.model.RegistroVehiculo;
import com.app.parqueadero.model.Rol;
import com.app.parqueadero.model.TipoVehiculo;
import com.app.parqueadero.model.Usuario;
import com.app.parqueadero.repository.RegistroVehiculoRepository;
import com.app.parqueadero.repository.TipoVehiculoRepository;
import com.app.parqueadero.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component

public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Autowired
    private RegistroVehiculoRepository registroVehiculoRepository;

    @Override
    public void run(String... args) throws Exception {
        crearUsuarios();
        crearTiposVehiculo();
    }

    private void crearUsuarios() {
        if (usuarioService.buscarPorEmail("admin@test.com").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setEmail("admin@test.com");
            admin.setPassword("1234");
            admin.setRol(Rol.ADMINISTRADOR);
            usuarioService.guardar(admin);
        }

        if (usuarioService.buscarPorEmail("acomodador@test.com").isEmpty()) {
            Usuario acomodador = new Usuario();
            acomodador.setNombre("Acomodador");
            acomodador.setEmail("acomodador@test.com");
            acomodador.setPassword("1234");
            acomodador.setRol(Rol.ACOMODADOR);
            usuarioService.guardar(acomodador);
        }

        if (usuarioService.buscarPorEmail("cliente@test.com").isEmpty()) {
            Usuario cliente = new Usuario();
            cliente.setNombre("Cliente");
            cliente.setEmail("cliente@test.com");
            cliente.setPassword("1234");
            cliente.setRol(Rol.CLIENTE);
            usuarioService.guardar(cliente);
        }
    }

    private void crearTiposVehiculo() {
        if (tipoVehiculoRepository.count() == 0) {
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Carro"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Moto"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Camión"));
            tipoVehiculoRepository.save(new TipoVehiculo(null, "Bus"));
        }
    }
}
