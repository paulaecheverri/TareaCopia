package com.ces2.clase5.models;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class Proyecto {

    private Integer id_proyecto;

    @NotBlank(message = "El nombre del proyecto no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre_proyecto;

    @NotNull(message = "De debe seleccionar un tipo de proyecto")
    private TipoProyecto tipo;

    @NotNull(message = "La fecha de inicio es obligatoria")
    @PastOrPresent(message = "La fecha no puede ser futura") // Validación lógica
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_inicio;

    private Integer id_arquitecto;

    // Getters y Setters
    public Integer getId_proyecto() { return id_proyecto; }
    public void setId_proyecto(Integer id_proyecto) { this.id_proyecto = id_proyecto; }
    public String getNombre_proyecto() { return nombre_proyecto; }
    public void setNombre_proyecto(String nombre_proyecto) { this.nombre_proyecto = nombre_proyecto; }
    public TipoProyecto getTipo() { return tipo; }
    public void setTipo(TipoProyecto tipo) { this.tipo = tipo; }
    public Integer getId_arquitecto() { return id_arquitecto; }
    public void setId_arquitecto(Integer id_arquitecto) { this.id_arquitecto = id_arquitecto; }
    public LocalDate getFecha_inicio() { return fecha_inicio; }
    public void setFecha_inicio(LocalDate fecha_inicio) { this.fecha_inicio = fecha_inicio; }
}