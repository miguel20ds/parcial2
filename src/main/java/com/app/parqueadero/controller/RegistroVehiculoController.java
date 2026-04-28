package com.app.parqueadero.controller;

import com.app.parqueadero.model.RegistroVehiculo;
import com.app.parqueadero.service.RegistroVehiculoService;
import com.app.parqueadero.service.TipoVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@Tag(name = "Registros de Vehículos", description = "Gestión de entradas y salidas")

public class RegistroVehiculoController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    // ── ADMIN: ver todos los registros ──
    @Operation(summary = "Listar todos los registros")
    @GetMapping("/admin/registros")
    public String listar(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        model.addAttribute("registro", new RegistroVehiculo());
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        return "admin/registros";
    }

    // ── ADMIN: guardar nueva entrada ──
    @Operation(summary = "Registrar entrada de vehículo")
    @PostMapping("/admin/registros/guardar")
    public String guardar(@ModelAttribute RegistroVehiculo registro) {
        registroVehiculoService.registrarEntrada(registro);
        return "redirect:/admin/registros";
    }

    // ── ADMIN: registrar salida ──
    @Operation(summary = "Registrar salida de vehículo")
    @GetMapping("/admin/registros/salida/{id}")
    public String registrarSalida(@PathVariable Long id) {
        registroVehiculoService.registrarSalida(id);
        return "redirect:/admin/registros";
    }

    // ── ADMIN: eliminar registro ──
    @Operation(summary = "Eliminar registro")
    @GetMapping("/admin/registros/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        registroVehiculoService.eliminar(id);
        return "redirect:/admin/registros";
    }

    // ── ACOMODADOR: ver registros y actualizar ubicacion ──
    @Operation(summary = "Ver registros como acomodador")
    @GetMapping("/acomodador/registros")
    public String listarAcomodador(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "acomodador/registros";
    }

    @Operation(summary = "Actualizar ubicación de vehículo")
    @PostMapping("/acomodador/registros/ubicacion/{id}")
    public String actualizarUbicacion(@PathVariable Long id,
                                      @RequestParam String ubicacion) {
        registroVehiculoService.actualizarUbicacion(id, ubicacion);
        return "redirect:/acomodador/registros";
    }

    // ── CLIENTE: solo ver ──
    @Operation(summary = "Ver registros como cliente")
    @GetMapping("/cliente/registros")
    public String listarCliente(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "cliente/registros";
    }
}
