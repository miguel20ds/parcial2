package com.app.parqueadero.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Tag(name = "Autenticación", description = "Manejo de login y sesión")

public class AuthController {

    @Operation(summary = "Mostrar formulario de login")
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    @Operation(summary = "Mostrar acceso denegado - error 403")
    @GetMapping("/403")
    public String accessDenied() {
        return "error/403";
    }
}
