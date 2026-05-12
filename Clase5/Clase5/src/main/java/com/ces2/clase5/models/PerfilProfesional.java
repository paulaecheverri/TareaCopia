package com.ces2.clase5.models;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;

public class PerfilProfesional {

    private Integer id_perfil; // PK de la tabla perfil

    @NotNull(message = "Debe estar ligado a un arquitecto")
    private Integer id_arquitecto; // FK hacia la tabla Arquitecto (Relación 1:1)

    @NotBlank(message = "El estudio asociado no puede estar vacío")
    private String estudio_asociado;

    @NotNull(message = "Los años de experiencia son obligatorios")
    private Integer anos_experiencia;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_ingreso;

    @NotNull(message = "Debe seleccionar un nivel de proyecto")
    private NivelProyecto nivel_proyecto;

    // --- AGREGAR ESTOS GETTERS Y SETTERS QUE FALTAN ---

    public Integer getId_arquitecto() { return id_arquitecto; }
    public void setId_arquitecto(Integer id_arquitecto) { this.id_arquitecto = id_arquitecto; }

    // Los demás getters y setters que ya tienes...
    public Integer getId_perfil() { return id_perfil; }
    public void setId_perfil(Integer id_perfil) { this.id_perfil = id_perfil; }
    public String getEstudio_asociado() { return estudio_asociado; }
    public void setEstudio_asociado(String estudio_asociado) { this.estudio_asociado = estudio_asociado; }
    public Integer getAnos_experiencia() { return anos_experiencia; }
    public void setAnos_experiencia(Integer anos_experiencia) { this.anos_experiencia = anos_experiencia; }
    public LocalDate getFecha_ingreso() { return fecha_ingreso; }
    public void setFecha_ingreso(LocalDate fecha_ingreso) { this.fecha_ingreso = fecha_ingreso; }
    public NivelProyecto getNivel_proyecto() { return nivel_proyecto; }
    public void setNivel_proyecto(NivelProyecto nivel_proyecto) { this.nivel_proyecto = nivel_proyecto; }
}