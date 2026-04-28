package com.app.parqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
@Schema(description = "Entidad que representa un usuario del sistema")

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del usuario", example = "1")
    private Long id;

    @NotBlank
    @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
    private String nombre;

    @NotBlank
    @Column(unique = true)
    @Schema(description = "Correo electrónico único del usuario", example = "admin@test.com")
    private String email;

    @NotBlank
    @Schema(description = "Contraseña encriptada del usuario")
    private String password;

    @Enumerated(EnumType.STRING)
    @Schema(description = "Rol del usuario en el sistema", example = "ADMINISTRADOR")
    private Rol rol;
}
