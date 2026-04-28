package com.app.parqueadero.controller;

import com.app.parqueadero.model.TipoVehiculo;
import com.app.parqueadero.service.TipoVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/tipos")
@Tag(name = "Tipos de Vehículo", description = "Gestión de tipos de vehículo")

public class TipoVehiculoController {

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    @Operation(summary = "Listar tipos de vehículo")
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        model.addAttribute("tipoVehiculo", new TipoVehiculo());
        return "admin/tipos";
    }

    @Operation(summary = "Guardar nuevo tipo de vehículo")
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute TipoVehiculo tipoVehiculo) {
        tipoVehiculoService.guardar(tipoVehiculo);
        return "redirect:/admin/tipos";
    }

    @Operation(summary = "Eliminar tipo de vehículo")
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        tipoVehiculoService.eliminar(id);
        return "redirect:/admin/tipos";
    }
}
