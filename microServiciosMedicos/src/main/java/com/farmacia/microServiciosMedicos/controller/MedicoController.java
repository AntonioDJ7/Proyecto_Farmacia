package main.java.com.farmacia.microServiciosMedicos.controller;

import main.java.com.farmacia.microServiciosMedicos.dto.MedicoDTO;
import main.java.com.farmacia.microServiciosMedicos.model.Medico;
import main.java.com.farmacia.microServiciosMedicos.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/v1/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> listarTodos() {
        List<Medico> medicos = medicoService.obtenerTodos();
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscarPorId(@PathVariable Long id) {
        Medico medico = medicoService.obtenerPorId(id);
        return ResponseEntity.ok(medico);
    }

    @PostMapping
    public ResponseEntity<Medico> registrar(@Valid @RequestBody MedicoDTO dto) {
        Medico nuevoMedico = medicoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMedico);
    }
}