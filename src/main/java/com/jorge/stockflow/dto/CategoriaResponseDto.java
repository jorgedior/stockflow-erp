package com.jorge.stockflow.dto;

import com.jorge.stockflow.model.enums.EstadoEntidad;

import java.time.LocalDateTime;
import java.util.UUID;

public record CategoriaResponseDto(
        UUID id,
        String nombre,
        String descripcion,
        EstadoEntidad estado,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {
}