package main.java.com.farmacia.microServiciosInventario.controller;

import main.java.com.farmacia.microServiciosInventario.dto.InventarioDTO;
import main.java.com.farmacia.microServiciosInventario.model.Inventario;
import main.java.com.farmacia.microServiciosInventario.service.InventarioService;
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
@RequestMapping("/api/v1/inventarios")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @GetMapping
    public ResponseEntity<List<Inventario>> listarTodo() {
        List<Inventario> lista = inventarioService.obtenerTodo();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/medicamento/{idMedicamento}")
    public ResponseEntity<Inventario> buscarPorMedicamento(@PathVariable Long idMedicamento) {
        Inventario item = inventarioService.obtenerPorIdMedicamento(idMedicamento);
        return ResponseEntity.ok(item);
    }

    @PostMapping
    public ResponseEntity<Inventario> actualizarStock(@Valid @RequestBody InventarioDTO dto) {
        Inventario actualizado = inventarioService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(actualizado);
    }
}