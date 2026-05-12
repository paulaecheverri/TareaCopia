package com.ces2.clase5.repositories;

import com.ces2.clase5.models.EquipoConstruccion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EquipoRepositorio {
    @Autowired
    private JdbcTemplate jdbc;

    public List<EquipoConstruccion> listarTodos() {
        String sql = "SELECT * FROM equipo_construccion";
        return jdbc.query(sql, (rs, rowNum) -> {
            EquipoConstruccion e = new EquipoConstruccion();
            e.setId_equipo(rs.getInt("id_equipo"));
            e.setNombre_equipo(rs.getString("nombre_equipo"));
            return e;
        });
    }
    public void crear(EquipoConstruccion e) {
        // Ajusta los nombres de las columnas a como los tengas en MySQL
        String sql = "INSERT INTO equipo_construccion (nombre_equipo, especialidad) VALUES (?, ?)";
        jdbc.update(sql, e.getNombre_equipo(), e.getEspecialidad());    }
}
