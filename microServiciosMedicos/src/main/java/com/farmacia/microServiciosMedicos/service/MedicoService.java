package main.java.com.farmacia.microServiciosMedicos.service;

import main.java.com.farmacia.microServiciosMedicos.dto.MedicoDTO;
import main.java.com.farmacia.microServiciosMedicos.model.Medico;
import main.java.com.farmacia.microServiciosMedicos.repository.MedicoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MedicoService {

    private static final Logger log = LoggerFactory.getLogger(MedicoService.class);

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> obtenerTodos() {
        log.info("Logs de ejecucion: Solicitando el listado de medicos del personal de salud.");
        return medicoRepository.findAll();
    }

    public Medico obtenerPorId(Long id) {
        log.info("Logs de ejecucion: Buscando registro de medico con ID: {}", id);
        return medicoRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: El medico con ID {} no existe.", id);
                    return new NoSuchElementException("El medico solicitado no fue encontrado.");
                });
    }

    public Medico guardar(MedicoDTO dto) {
        log.info("Logs de ejecucion: Registrando nuevo medico con RUN: {}", dto.getRun());
        Medico medico = new Medico();
        medico.setRun(dto.getRun());
        medico.setNombres(dto.getNombres());
        medico.setApellidos(dto.getApellidos());
        medico.setEspecialidad(dto.getEspecialidad());
        return medicoRepository.save(medico);
    }
}