package main.java.com.farmacia.microServiciosMedicos.repository;

import main.java.com.farmacia.microServiciosMedicos.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    Optional<Medico> findByRun(String run);
}