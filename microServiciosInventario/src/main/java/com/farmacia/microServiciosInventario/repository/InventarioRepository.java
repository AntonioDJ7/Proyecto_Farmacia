package main.java.com.farmacia.microServiciosInventario.repository;

import main.java.com.farmacia.microServiciosInventario.model.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    Optional<Inventario> findByIdMedicamento(Long idMedicamento);
}