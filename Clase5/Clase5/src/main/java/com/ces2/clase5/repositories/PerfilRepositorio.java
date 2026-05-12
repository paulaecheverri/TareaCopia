package com.ces2.clase5.repositories;

import com.ces2.clase5.models.NivelProyecto;
import com.ces2.clase5.models.PerfilProfesional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.dao.EmptyResultDataAccessException;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class PerfilRepositorio implements DAO<PerfilProfesional> {

    private final JdbcTemplate jdbcTemplate;

    public PerfilRepositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<PerfilProfesional> rowMapper = (rs, rowNum) -> {
        PerfilProfesional p = new PerfilProfesional();
        p.setId_perfil(rs.getInt("id_perfil"));
        p.setId_arquitecto(rs.getInt("id_arquitecto"));
        p.setEstudio_asociado(rs.getString("estudio_asociado"));
        p.setAnos_experiencia(rs.getInt("anos_experiencia"));
        p.setFecha_ingreso(rs.getDate("fecha_ingreso").toLocalDate());

        // SOLUCIÓN AL ERROR: Convertir a Mayúsculas para que Java lo entienda
        String nivelStr = rs.getString("nivel_proyecto");
        if (nivelStr != null) {
            // .toUpperCase() es la clave aquí
            p.setNivel_proyecto(NivelProyecto.valueOf(nivelStr.trim().toUpperCase()));
        }

        return p;
    };

    // ESTE ES EL MÉTODO QUE LE FALTABA A TU CONTROLADOR
    public PerfilProfesional buscarPorId(Integer id) {
        String sql = "SELECT * FROM perfil_profesional WHERE id_perfil = ?";
        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public Integer crear(PerfilProfesional p) {
        String sql = "INSERT INTO perfil_profesional (id_arquitecto, estudio_asociado, anos_experiencia, fecha_ingreso, nivel_proyecto) VALUES (?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, p.getId_arquitecto());
            ps.setString(2, p.getEstudio_asociado());
            ps.setInt(3, p.getAnos_experiencia());
            ps.setDate(4, Date.valueOf(p.getFecha_ingreso()));

            // CONVERSIÓN CRÍTICA: De Enum Java a String minúsculas para MySQL
            // Dentro del método crear
            ps.setString(5, p.getNivel_proyecto().name().toLowerCase());
            return ps;
        }, keyHolder);

        return Objects.requireNonNull(keyHolder.getKey()).intValue();
    }

    @Override
    public String eliminar(Integer id) {
        // Asegúrate de que el parámetro sea id_perfil (la PK)
        int res = jdbcTemplate.update("DELETE FROM perfil_profesional WHERE id_perfil = ?", id);
        return res == 1 ? "Eliminado" : "Error";
    }

    public PerfilProfesional buscarPorArquitecto(Integer idArquitecto) {
        String sql = "SELECT * FROM perfil_profesional WHERE id_arquitecto = ?";
        return jdbcTemplate.query(sql, rowMapper, idArquitecto)
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public String actualizar(PerfilProfesional p, Integer id) {
        String sql = "UPDATE perfil_profesional SET estudio_asociado = ?, anos_experiencia = ?, fecha_ingreso = ?, nivel_proyecto = ? WHERE id_perfil = ?";
        // IMPORTANTE: .name().toLowerCase() para que coincida con el ENUM de la BD
        int res = jdbcTemplate.update(sql,
                p.getEstudio_asociado(),
                p.getAnos_experiencia(),
                Date.valueOf(p.getFecha_ingreso()),
                p.getNivel_proyecto().name().toLowerCase(),
                id);
        return res == 1 ? "Perfil actualizado" : "Error al actualizar";
    }

    // Métodos obligatorios de la interfaz DAO
    @Override public Optional<PerfilProfesional> buscar(Integer id) { return Optional.ofNullable(buscarPorId(id)); }

    @Override public List<PerfilProfesional> list() { return jdbcTemplate.query("SELECT * FROM perfil_profesional", rowMapper); }
    @Override public Integer getTotalElements() { return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM perfil_profesional", Integer.class); }
    @Override public List<PerfilProfesional> myPagination(int page, int size) { return List.of(); }
}