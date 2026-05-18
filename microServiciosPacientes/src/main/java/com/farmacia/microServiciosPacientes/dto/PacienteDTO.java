package com.farmacia.microServiciosPacientes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class PacienteDTO {

    @NotBlank(message = "El RUN es un campo obligatorio")
    @Size(min = 9, max = 15, message = "El RUN debe tener una longitud valida")
    private String run;

    @NotBlank(message = "El nombre es un campo obligatorio")
    private String nombres;

    @NotBlank(message = "El apellido es un campo obligatorio")
    private String apellidos;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El correo electronico es obligatorio")
    private String correo;

    private String debaAlergias;

    public PacienteDTO() {
    }

    public String getRun() {
        return run;
    }

    public void setRun(String run) {
        this.run = run;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDebaAlergias() {
        return debaAlergias;
    }

    public void setDebaAlergias(String debaAlergias) {
        this.debaAlergias = debaAlergias;
    }
}