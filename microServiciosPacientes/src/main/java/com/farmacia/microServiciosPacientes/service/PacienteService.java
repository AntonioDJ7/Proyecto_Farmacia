package com.farmacia.microServiciosPacientes.service;

import com.farmacia.microServiciosPacientes.dto.PacienteDTO;
import com.farmacia.microServiciosPacientes.model.Paciente;
import com.farmacia.microServiciosPacientes.repository.PacienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PacienteService {

    private static final Logger log = LoggerFactory.getLogger(PacienteService.class);

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> obtenerTodos() {
        log.info("Logs de ejecucion: Solicitando el listado completo de pacientes registrados.");
        return pacienteRepository.findAll();
    }

    public Paciente obtenerPorId(Long id) {
        log.info("Logs de ejecucion: Buscando registro de paciente con ID: {}", id);
        return pacienteRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: El paciente con ID {} no existe.", id);
                    return new NoSuchElementException("El paciente solicitado no fue encontrado.");
                });
    }

    public Paciente guardar(PacienteDTO dto) {
        log.info("Logs de ejecucion: Procesando el registro del paciente con RUN: {}", dto.getRun());
        Paciente paciente = new Paciente();
        paciente.setRun(dto.getRun());
        paciente.setNombres(dto.getNombres());
        paciente.setApellidos(dto.getApellidos());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());
        paciente.setCorreo(dto.getCorreo());
        paciente.setDebaAlergias(dto.getDebaAlergias());
        return pacienteRepository.save(paciente);
    }
}