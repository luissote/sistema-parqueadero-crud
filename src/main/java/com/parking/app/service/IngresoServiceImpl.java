package com.parking.app.service;

import com.parking.app.dto.IngresoRequestDTO;
import com.parking.app.dto.IngresoResponseDTO;
import com.parking.app.exception.BusinessException;
import com.parking.app.exception.ResourceNotFoundException;
import com.parking.app.mapper.IngresoMapper;
import com.parking.app.model.Ingreso;
import com.parking.app.repository.IngresoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class IngresoServiceImpl implements IngresoService {

    private final IngresoRepository repository;
    private final IngresoMapper mapper;

    public IngresoServiceImpl(IngresoRepository repository, IngresoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public IngresoResponseDTO registrarEntrada(IngresoRequestDTO request) {
        repository.findByPlacaAndEstado(request.getPlaca(), "ACTIVO")
                .ifPresent(i -> {
                    throw new BusinessException("El vehículo ya está dentro");
                });

        Ingreso ingreso = new Ingreso();
        ingreso.setPlaca(request.getPlaca());
        ingreso.setFechaEntrada(LocalDateTime.now());
        ingreso.setEstado("ACTIVO");

        repository.save(ingreso);

        return mapper.toDTO(ingreso);
    }

    @Override
    public IngresoResponseDTO registrarSalida(String placa) {

        placa = placa.toUpperCase().trim();

        Ingreso ingreso = repository.findByPlacaAndEstado(placa, "ACTIVO")
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado o no activo"));

        ingreso.setFechaSalida(LocalDateTime.now());
        ingreso.setEstado("FINALIZADO");

        repository.save(ingreso);

        return mapper.toDTO(ingreso);
    }

    @Override
    public IngresoResponseDTO obtenerPorId(Long id) {
        Ingreso ingreso = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ingreso no encontrado"));

        return mapper.toDTO(ingreso);
    }

    @Override
    public List<IngresoResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

}
