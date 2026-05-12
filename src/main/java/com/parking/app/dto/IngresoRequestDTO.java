package com.parking.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class IngresoRequestDTO {


    @NotBlank(message = "La placa es obligatoria")
    @Pattern(
            regexp = "^[A-Z]{3}[0-9]{3}$",
            message = "Formato de placa inválido (Ej: ABC123)"
    )
    private String placa;
}
