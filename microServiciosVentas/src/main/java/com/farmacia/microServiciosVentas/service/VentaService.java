package main.java.com.farmacia.microServiciosVentas.service;

import main.java.com.farmacia.microServiciosVentas.dto.VentaDTO;
import main.java.com.farmacia.microServiciosVentas.model.Venta;
import main.java.com.farmacia.microServiciosVentas.repository.VentaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class VentaService {

    private static final Logger log = LoggerFactory.getLogger(VentaService.class);

    @Autowired
    private VentaRepository ventaRepository;

    public List<Venta> obtenerTodas() {
        log.info("Logs de ejecucion: Obteniendo el registro historico de ventas realizadas.");
        return ventaRepository.findAll();
    }

    public Venta obtenerPorId(Long id) {
        log.info("Logs de ejecucion: Consultando comprobante de venta con ID: {}", id);
        return ventaRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Error de busqueda: La venta con ID {} no esta registrada.", id);
                    return new NoSuchElementException("El registro de venta solicitado no existe.");
                });
    }

    public Venta guardar(VentaDTO dto) {
        log.info("Logs de ejecucion: Procesando nueva venta por caja. Receta ID: {}, Total: ${}", dto.getIdReceta(), dto.getTotal());
        Venta venta = new Venta();
        venta.setIdReceta(dto.getIdReceta());
        venta.setFechaHora(dto.getFechaHora());
        venta.setTotal(dto.getTotal());
        return ventaRepository.save(venta);
    }
}
