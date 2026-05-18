package main.java.com.farmacia.microServiciosInventario.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class InventarioDTO {

    @NotNull(message = "El ID del medicamento es obligatorio")
    private Long idMedicamento;

    @NotNull(message = "El stock inicial no puede ser nulo")
    @Min(value = 0, message = "El stock disponible no puede ser negativo")
    private Integer stock;

    public InventarioDTO() {
    }

    public Long getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(Long idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}