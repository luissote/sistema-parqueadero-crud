package com.parking.app.service;

import com.parking.app.dto.IngresoRequestDTO;
import com.parking.app.dto.IngresoResponseDTO;

import java.util.List;

public interface IngresoService {

    IngresoResponseDTO registrarEntrada(IngresoRequestDTO request);

    IngresoResponseDTO registrarSalida(String placa);

    IngresoResponseDTO obtenerPorId(Long id);

    List<IngresoResponseDTO> listarTodos();
}
