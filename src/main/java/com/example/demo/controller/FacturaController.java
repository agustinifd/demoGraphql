package com.example.demo.controller;

import com.example.demo.entity.Factura;
import com.example.demo.repository.FacturaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaRepo facturaRepo;

    @GetMapping("/all")
    public ResponseEntity<List<Factura>> listarTodos() {
        return ResponseEntity.ok(facturaRepo.findAll());
    }

    @GetMapping()
    public ResponseEntity<?> listar(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Long clientId
    ) {
        if (id != null) {
            return facturaRepo.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } else if (clientId != null) {
            return ResponseEntity.ok(facturaRepo.findByClientId(clientId));
        } else {
            return ResponseEntity.ok(facturaRepo.findAll());
        }
    }
}
