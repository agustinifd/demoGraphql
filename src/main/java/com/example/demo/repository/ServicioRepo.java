package com.example.demo.repository;

import com.example.demo.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServicioRepo extends JpaRepository<Servicio, Long> {
   List<Servicio> findByClientId(Long clientId);
}
