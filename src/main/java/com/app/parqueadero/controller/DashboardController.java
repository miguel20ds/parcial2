package com.app.parqueadero.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Tag(name = "Dashboard", description = "Redirección según rol del usuario")

public class DashboardController {

    @Operation(summary = "Redirigir al usuario según su rol")
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication.getAuthorities().contains(
                new SimpleGrantedAuthority("ROLE_ADMINISTRADOR"))) {
            return "redirect:/admin/registros";
        } else if (authentication.getAuthorities().contains(
                new SimpleGrantedAuthority("ROLE_ACOMODADOR"))) {
            return "redirect:/acomodador/registros";
        } else {
            return "redirect:/cliente/registros";
        }
    }
}
