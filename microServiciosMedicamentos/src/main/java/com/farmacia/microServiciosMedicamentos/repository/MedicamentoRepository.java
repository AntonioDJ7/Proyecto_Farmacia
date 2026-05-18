package main.java.com.farmacia.microServiciosMedicamentos.repository;

import main.java.com.farmacia.microServiciosMedicamentos.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
    Optional<Medicamento> findByCodigo(String codigo);
}
