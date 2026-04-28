package com.app.parqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tipo_vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entidad que representa un tipo de vehículo")

public class TipoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del tipo de vehículo", example = "1")
    private Long id;

    @NotBlank
    @Schema(description = "Nombre del tipo de vehículo", example = "Carro")
    private String nombre;
}
