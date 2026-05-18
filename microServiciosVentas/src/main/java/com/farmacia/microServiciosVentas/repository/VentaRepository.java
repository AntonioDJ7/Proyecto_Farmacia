package main.java.com.farmacia.microServiciosVentas.repository;

import main.java.com.farmacia.microServiciosVentas.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
}