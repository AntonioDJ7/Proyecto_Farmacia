package main.java.com.farmacia.microServiciosRecetas.repository;

import main.java.com.farmacia.microServiciosRecetas.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {
    List<Receta> findByIdPaciente(Long idPaciente);
}