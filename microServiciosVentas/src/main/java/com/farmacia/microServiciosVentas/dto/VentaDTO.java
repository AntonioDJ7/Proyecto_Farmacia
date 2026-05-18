package main.java.com.farmacia.microServiciosVentas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class VentaDTO {

    @NotNull(message = "El ID de la receta asociada es obligatorio")
    private Long idReceta;

    @NotNull(message = "La fecha y hora de la venta no pueden ser nulas")
    private LocalDateTime fechaHora;

    @NotNull(message = "El total de la venta no puede ser nulo")
    @Min(value = 0, message = "El total de la venta no puede ser negativo")
    private Integer total;

    public VentaDTO() {
    }

    public Long getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(Long idReceta) {
        this.idReceta = idReceta;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}