package com.parking.app.controller;


import com.parking.app.dto.IngresoRequestDTO;
import com.parking.app.dto.IngresoResponseDTO;
import com.parking.app.service.IngresoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingresos")
public class IngresoController {

    private final IngresoService service;

    public IngresoController(IngresoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<IngresoResponseDTO>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IngresoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping("/entrada")
    public ResponseEntity<IngresoResponseDTO> registrarEntrada(
            @Valid @RequestBody IngresoRequestDTO request) {

        return ResponseEntity.ok(service.registrarEntrada(request));
    }

    @PostMapping("/salida/{placa}")
    public ResponseEntity<IngresoResponseDTO> registrarSalida(
            @PathVariable String placa) {

        return ResponseEntity.ok(service.registrarSalida(placa));
    }
}
