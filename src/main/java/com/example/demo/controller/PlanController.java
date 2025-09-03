package com.example.demo.controller;

import com.example.demo.entity.Plan;
import com.example.demo.repository.PlanRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/planes")
@RequiredArgsConstructor
public class PlanController {

    private final PlanRepo planRepo;

    @GetMapping
    public ResponseEntity<List<Plan>> listarTodos() {
        return ResponseEntity.ok(planRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plan> listarPorId(@PathVariable Long id) {
        return planRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
