package main.java.com.farmacia.microServiciosMedicamentos.service;

import main.java.com.farmacia.microServiciosMedicamentos.dto.MedicamentoDTO;
import main.java.com.farmacia.microServiciosMedicamentos.model.Medicamento;
import main.java.com.farmacia.microServiciosMedicamentos.repository.MedicamentoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MedicamentoService {

    private static final Logger log = LoggerFactory.getLogger(MedicamentoService.class);

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public List<Medicamento> obtenerTodos() {
        log.info("Logs de ejecucion: Listando catalogo de medicamentos disponibles.");
        return medicamentoRepository.findAll();
    }

    public Medicamento obtenerPorId(Long id) {
        log.info("Logs de ejecucion: Buscando medicamento con ID: {}", id);
        return medicamentoRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: El medicamento con ID {} no existe.", id);
                    return new NoSuchElementException("El medicamento solicitado no existe.");
                });
    }

    public Medicamento guardar(MedicamentoDTO dto) {
        log.info("Logs de ejecucion: Guardando nuevo medicamento: {} (Codigo: {})", dto.getNombre(), dto.getCodigo());
        Medicamento medicamento = new Medicamento();
        medicamento.setCodigo(dto.getCodigo());
        medicamento.setNombre(dto.getNombre());
        medicamento.setPrecio(dto.getPrecio());
        return medicamentoRepository.save(medicamento);
    }
}