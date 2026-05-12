package com.parking.app.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;


import java.time.LocalDateTime;
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IngresoResponseDTO {

    private Long id;
    private String placa;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;
    private String estado;

}
