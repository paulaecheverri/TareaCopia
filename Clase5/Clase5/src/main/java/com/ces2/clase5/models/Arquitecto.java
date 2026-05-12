package com.ces2.clase5.models;

import jakarta.validation.constraints.*;
import java.io.Serializable;

public class Arquitecto implements Serializable {

    // Cambiado a NotNull para manejar el ID en ediciones
    @NotNull(message = "el id no puede ser nulo")
    private Integer id_arquitecto;

    @NotBlank(message = "el nombre es obligatorio")
    @Size(min = 3, max = 100, message = "nombre entre 3 y 100 letras")
    private String nombre_completo;

    @NotNull(message = "debe elegir un enfoque")
    private EnfoqueDiseno enfoque_diseno;

    // IMPORTANTE: El nombre de la variable en Java es 'numero_colegiado'
    // para que coincida con tu base de datos numero_colegiado
    @NotBlank(message = "el numero de colegiado es necesario")
    private String numero_colegiado;

    private Boolean activo;

    // Relación 1:1 con PerfilProfesional
    // Esto quita el error rojo en el repositorio
    private PerfilProfesional perfil;

    public Arquitecto() {
        this.id_arquitecto = 0;
        this.activo = true;
    }

    // --- GETTERS Y SETTERS ---

    public Integer getId_arquitecto() {
        return id_arquitecto;
    }

    public void setId_arquitecto(Integer id_arquitecto) {
        this.id_arquitecto = id_arquitecto;
    }

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public EnfoqueDiseno getEnfoque_diseno() {
        return enfoque_diseno;
    }

    public void setEnfoque_diseno(EnfoqueDiseno enfoque_diseno) {
        this.enfoque_diseno = enfoque_diseno;
    }

    public String getNumero_colegiado() {
        return numero_colegiado;
    }

    public void setNumero_colegiado(String numero_colegiado) {
        this.numero_colegiado = numero_colegiado;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    // Getter y Setter para el perfil (Solución definitiva al error de la imagen 0d8147)
    public PerfilProfesional getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilProfesional perfil) {
        this.perfil = perfil;
    }

    @Override
    public String toString() {
        return "id=" + id_arquitecto + ", nombre=" + nombre_completo + ", enfoque=" + enfoque_diseno;
    }
}