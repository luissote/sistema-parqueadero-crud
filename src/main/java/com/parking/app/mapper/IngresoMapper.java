package com.parking.app.mapper;

import com.parking.app.dto.IngresoResponseDTO;
import com.parking.app.model.Ingreso;
import org.springframework.stereotype.Component;

@Component
public class IngresoMapper {

    public IngresoResponseDTO toDTO(Ingreso ingreso) {

        IngresoResponseDTO dto = new IngresoResponseDTO();
        dto.setId(ingreso.getId());
        dto.setPlaca(ingreso.getPlaca());
        dto.setFechaEntrada(ingreso.getFechaEntrada());
        dto.setFechaSalida(ingreso.getFechaSalida());
        dto.setEstado(ingreso.getEstado());

        return dto;
    }
}
