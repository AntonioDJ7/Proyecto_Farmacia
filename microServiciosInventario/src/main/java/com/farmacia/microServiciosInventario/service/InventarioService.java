package main.java.com.farmacia.microServiciosInventario.service;

import main.java.com.farmacia.microServiciosInventario.dto.InventarioDTO;
import main.java.com.farmacia.microServiciosInventario.model.Inventario;
import main.java.com.farmacia.microServiciosInventario.repository.InventarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class InventarioService {

    private static final Logger log = LoggerFactory.getLogger(InventarioService.class);

    @Autowired
    private InventarioRepository inventarioRepository;

    public List<Inventario> obtenerTodo() {
        log.info("Logs de ejecucion: Solicitando el reporte de stock global en bodega.");
        return inventarioRepository.findAll();
    }

    public Inventario obtenerPorIdMedicamento(Long idMedicamento) {
        log.info("Logs de ejecucion: Consultando stock para el Medicamento ID: {}", idMedicamento);
        return inventarioRepository.findByIdMedicamento(idMedicamento)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: No se encontro registro de inventario para el Medicamento ID {}", idMedicamento);
                    return new NoSuchElementException("El medicamento consultado no esta registrado en el inventario.");
                });
    }

    public Inventario guardar(InventarioDTO dto) {
        log.info("Logs de ejecucion: Actualizando existencias del Medicamento ID: {}. Nuevo stock: {}", dto.getIdMedicamento(), dto.getStock());
        
        // Si ya existe en la bodega lo actualizamos, si no, creamos un registro limpio
        Inventario inventario = inventarioRepository.findByIdMedicamento(dto.getIdMedicamento())
                .orElse(new Inventario());
                
        inventario.setIdMedicamento(dto.getIdMedicamento());
        inventario.setStock(dto.getStock());
        return inventarioRepository.save(inventario);
    }
}