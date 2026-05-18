package main.java.com.farmacia.microServiciosRecetas.controller;

import main.java.com.farmacia.microServiciosRecetas.dto.RecetaDTO;
import main.java.com.farmacia.microServiciosRecetas.model.Receta;
import main.java.com.farmacia.microServiciosRecetas.service.RecetaService;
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
@RequestMapping("/api/v1/recetas")
public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    @GetMapping
    public ResponseEntity<List<Receta>> listarTodas() {
        List<Receta> recetas = recetaService.obtenerTodas();
        return ResponseEntity.ok(recetas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Receta> buscarPorId(@PathVariable Long id) {
        Receta receta = recetaService.obtenerPorId(id);
        return ResponseEntity.ok(receta);
    }

    @PostMapping
    public ResponseEntity<Receta> registrar(@Valid @RequestBody RecetaDTO dto) {
        Receta nuevaReceta = recetaService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaReceta);
    }
}
