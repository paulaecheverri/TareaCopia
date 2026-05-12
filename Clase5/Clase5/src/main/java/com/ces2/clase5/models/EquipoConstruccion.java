package com.ces2.clase5.models;

public class EquipoConstruccion {
    private Integer id_equipo;
    private String nombre_equipo;
    private String especialidad; // Ej: Estructuras, Acabados, etc.

    // Getters y Setters

    public Integer getId_equipo() {
        return id_equipo;
    }

    public void setId_equipo(Integer id_equipo) {
        this.id_equipo = id_equipo;
    }

    public String getNombre_equipo() {
        return nombre_equipo;
    }

    public void setNombre_equipo(String nombre_equipo) {
        this.nombre_equipo = nombre_equipo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}
