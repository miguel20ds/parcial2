package com.app.parqueadero.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "registro_vehiculo")
@Data
@Schema(description = "Entidad que representa el registro de entrada/salida de un vehículo")

public class RegistroVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del registro", example = "1")
    private Long id;

    @NotBlank
    @Size(max = 6, message = "La placa no puede superar 6 caracteres")
    @Column(length = 6)
    @Schema(description = "Placa del vehículo, máximo 6 caracteres", example = "ABC123")
    private String placa;

    @Schema(description = "Fecha y hora de entrada del vehículo", example = "2024-01-15T08:30:00")
    private LocalDateTime horaEntrada;

    private LocalDateTime horaSalida; // null hasta que el vehículo salga

    @NotBlank
    @Schema(description = "Ubicación asignada en el parqueadero", example = "A-2")
    private String ubicacion;

    @ManyToOne
    @JoinColumn(name = "tipo_vehiculo_id")
    @Schema(description = "Tipo de vehículo asociado al registro")
    private TipoVehiculo tipoVehiculo;
}
