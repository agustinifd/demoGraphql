package com.example.demo.controller;

import com.example.demo.repository.ServicioRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioRepo servicioRepo;

    @GetMapping
    public ResponseEntity<?> listar(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) Long clientId
    ) {
        if (id != null) {
            return servicioRepo.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } else if (clientId != null) {
            return ResponseEntity.ok(servicioRepo.findByClientId(clientId));
        } else {
            return ResponseEntity.ok(servicioRepo.findAll());
        }
    }
}
