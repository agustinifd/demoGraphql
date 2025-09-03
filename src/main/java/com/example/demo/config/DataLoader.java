package com.example.demo.config;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ClienteRepo clienteRepo;
    private final FacturaRepo facturaRepo;
    private final PlanRepo planRepo;
    private final ServicioRepo servicioRepo;

    @Override
    public void run(String... args) {

        Cliente cliente1 = new Cliente();
        cliente1.setNombre("Juan");
        cliente1.setApellido("Pérez");
        cliente1.setEmail("juan.perez@example.com");
        cliente1.setDireccion("Calle 123, Montevideo");
        clienteRepo.save(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setNombre("Ana");
        cliente2.setApellido("García");
        cliente2.setEmail("ana.garcia@example.com");
        cliente2.setDireccion("Av. 18 de Julio 456, Montevideo");
        clienteRepo.save(cliente2);

        Plan planInternet = new Plan();
        planInternet.setNombre("Fibra 200Mb");
        planInternet.setDescripcion("Internet fibra óptica 200Mb");
        planInternet.setPrecioMensual(1500f);
        planInternet.setVelocidadMbps(200);
        planInternet.setMinutos(0);
        planInternet.setDatosGb(0);
        planRepo.save(planInternet);

        Plan planMovil = new Plan();
        planMovil.setNombre("Móvil 10GB");
        planMovil.setDescripcion("Plan móvil con 10GB y 200 minutos");
        planMovil.setPrecioMensual(800f);
        planMovil.setVelocidadMbps(0);
        planMovil.setMinutos(200);
        planMovil.setDatosGb(10);
        planRepo.save(planMovil);

        Servicio servicio1 = new Servicio();
        servicio1.setNumeroServicio("SVC-1001");
        servicio1.setTipo("INTERNET");
        servicio1.setEstado("ACTIVO");
        servicio1.setPlanId(planInternet.getId());
        servicio1.setClientId(cliente1.getId());
        servicioRepo.save(servicio1);

        Servicio servicio2 = new Servicio();
        servicio2.setNumeroServicio("SVC-2001");
        servicio2.setTipo("MOVIL");
        servicio2.setEstado("ACTIVO");
        servicio2.setPlanId(planMovil.getId());
        servicio2.setClientId(cliente1.getId());
        servicioRepo.save(servicio2);

        Servicio servicio3 = new Servicio();
        servicio3.setNumeroServicio("SVC-3001");
        servicio3.setTipo("INTERNET");
        servicio3.setEstado("SUSPENDIDO");
        servicio3.setPlanId(planInternet.getId());
        servicio3.setClientId(cliente2.getId());
        servicioRepo.save(servicio3);

        Factura factura1 = new Factura();
        factura1.setNumero("FAC-001");
        factura1.setFechaEmision(LocalDateTime.now().minusDays(30));
        factura1.setFechaVencimiento(LocalDateTime.now().minusDays(5));
        factura1.setMontonTotal(1500f);
        factura1.setEstado("PAGADA");
        factura1.setClientId(cliente1.getId());
        facturaRepo.save(factura1);

        Factura factura2 = new Factura();
        factura2.setNumero("FAC-002");
        factura2.setFechaEmision(LocalDateTime.now().minusDays(10));
        factura2.setFechaVencimiento(LocalDateTime.now().plusDays(20));
        factura2.setMontonTotal(800f);
        factura2.setEstado("PENDIENTE");
        factura2.setClientId(cliente1.getId());
        facturaRepo.save(factura2);

        Factura factura3 = new Factura();
        factura3.setNumero("FAC-003");
        factura3.setFechaEmision(LocalDateTime.now().minusDays(15));
        factura3.setFechaVencimiento(LocalDateTime.now().minusDays(1));
        factura3.setMontonTotal(1500f);
        factura3.setEstado("VENCIDA");
        factura3.setClientId(cliente2.getId());
        facturaRepo.save(factura3);
    }
}
