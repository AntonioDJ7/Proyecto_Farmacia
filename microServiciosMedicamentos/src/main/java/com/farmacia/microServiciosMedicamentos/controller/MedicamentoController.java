package main.java.com.farmacia.microServiciosMedicamentos.controller;

import main.java.com.farmacia.microServiciosMedicamentos.dto.MedicamentoDTO;
import main.java.com.farmacia.microServiciosMedicamentos.model.Medicamento;
import main.java.com.farmacia.microServiciosMedicamentos.service.MedicamentoService;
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
@RequestMapping("/api/v1/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    @GetMapping
    public ResponseEntity<List<Medicamento>> listarTodos() {
        List<Medicamento> medicamentos = medicamentoService.obtenerTodos();
        return ResponseEntity.ok(medicamentos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> buscarPorId(@PathVariable Long id) {
        Medicamento medicamento = medicamentoService.obtenerPorId(id);
        return ResponseEntity.ok(medicamento);
    }

    @PostMapping
    public ResponseEntity<Medicamento> registrar(@Valid @RequestBody MedicamentoDTO dto) {
        Medicamento nuevo = medicamentoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
}