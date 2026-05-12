package com.ces2.clase5.models;

import java.time.LocalDate;

public class Colaboracion {
    private Integer id_colaboracion; // Clave primaria
    private Integer id_arquitecto;   // FK
    private Integer id_equipo;       // FK
    private String rol_en_equipo;    // Enum en BD
    private LocalDate fecha_asignacion;

    // Getters y Setters
    public Integer getId_colaboracion() { return id_colaboracion; }
    public void setId_colaboracion(Integer id) { this.id_colaboracion = id; }
    public Integer getId_arquitecto() { return id_arquitecto; }
    public void setId_arquitecto(Integer id) { this.id_arquitecto = id; }
    public Integer getId_equipo() { return id_equipo; }
    public void setId_equipo(Integer id) { this.id_equipo = id; }
    public String getRol_en_equipo() { return rol_en_equipo; }
    public void setRol_en_equipo(String rol) { this.rol_en_equipo = rol; }
    public LocalDate getFecha_asignacion() { return fecha_asignacion; }
    public void setFecha_asignacion(LocalDate fecha) { this.fecha_asignacion = fecha; }
}