package main.java.com.farmacia.microServiciosRecetas.service;

import main.java.com.farmacia.microServiciosRecetas.dto.RecetaDTO;
import main.java.com.farmacia.microServiciosRecetas.model.Receta;
import main.java.com.farmacia.microServiciosRecetas.repository.RecetaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RecetaService {

    private static final Logger log = LoggerFactory.getLogger(RecetaService.class);

    @Autowired
    private RecetaRepository recetaRepository;

    public List<Receta> obtenerTodas() {
        log.info("Logs de ejecucion: Solicitando el historial global de recetas emitidas.");
        return recetaRepository.findAll();
    }

    public Receta obtenerPorId(Long id) {
        log.info("Logs de ejecucion: Buscando receta medica con ID: {}", id);
        return recetaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: La receta con ID {} no existe.", id);
                    return new NoSuchElementException("La receta solicitada no fue encontrada.");
                });
    }

    public Receta guardar(RecetaDTO dto) {
        log.info("Logs de ejecucion: Emitiendo nueva receta para el Paciente ID: {} por el Medico ID: {}", dto.getIdPaciente(), dto.getIdMedico());
        Receta receta = new Receta();
        receta.setIdPaciente(dto.getIdPaciente());
        receta.setIdMedico(dto.getIdMedico());
        receta.setFecha(dto.getFecha());
        receta.setDiagnostico(dto.getDiagnostico());
        return recetaRepository.save(receta);
    }
}
