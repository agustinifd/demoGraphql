package com.example.demo.repository;

import com.example.demo.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacturaRepo extends JpaRepository<Factura, Long> {
    List<Factura> findByClientId(Long clientId);
}
