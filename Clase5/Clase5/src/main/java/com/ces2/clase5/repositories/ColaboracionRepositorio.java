package com.ces2.clase5.repositories;

import com.ces2.clase5.models.Colaboracion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;
import java.util.Map;

@Repository
public class ColaboracionRepositorio {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void guardar(Colaboracion c) {
        String sql = "INSERT INTO colaboracion_arquitectonica (id_arquitecto, id_equipo, rol_en_equipo, fecha_asignacion) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, c.getId_arquitecto(), c.getId_equipo(), c.getRol_en_equipo(), c.getFecha_asignacion());
    }

    public List<Map<String, Object>> listarPorArquitecto(Integer id) {
        String sql = "SELECT c.*, e.nombre_equipo FROM colaboracion_arquitectonica c " +
                "JOIN equipo_construccion e ON c.id_equipo = e.id_equipo " +
                "WHERE c.id_arquitecto = ?";
        return jdbcTemplate.queryForList(sql, id);
    }

    public void actualizar(Colaboracion c) {
        String sql = "UPDATE colaboracion_arquitectonica SET id_equipo = ?, rol_en_equipo = ?, fecha_asignacion = ? WHERE id_colaboracion = ?";
        jdbcTemplate.update(sql, c.getId_equipo(), c.getRol_en_equipo(), c.getFecha_asignacion(), c.getId_colaboracion());
    }

    // Para el botón de Eliminar (Punto 19)
    public void eliminar(Integer idColab) {
        String sql = "DELETE FROM colaboracion_arquitectonica WHERE id_colaboracion = ?";
        jdbcTemplate.update(sql, idColab);
    }

    // Necesitamos este para cargar los datos actuales en el formulario de edición
    public Colaboracion buscarPorId(Integer idColab) {
        String sql = "SELECT * FROM colaboracion_arquitectonica WHERE id_colaboracion = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{idColab}, (rs, rowNum) -> {
            Colaboracion c = new Colaboracion();
            c.setId_colaboracion(rs.getInt("id_colaboracion"));
            c.setId_arquitecto(rs.getInt("id_arquitecto"));
            c.setId_equipo(rs.getInt("id_equipo"));
            c.setRol_en_equipo(rs.getString("rol_en_equipo"));
            c.setFecha_asignacion(rs.getDate("fecha_asignacion").toLocalDate());
            return c;
        });
    }
}