package com.ces2.clase5.repositories;

import com.ces2.clase5.models.Arquitecto;
import com.ces2.clase5.models.EnfoqueDiseno;
import com.ces2.clase5.models.PerfilProfesional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ArquitectoRepositorio implements DAO<Arquitecto> {

    private final JdbcTemplate jdbcTemplate;

    public ArquitectoRepositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Arquitecto> rowMapper = (rs, rowNum) -> {
        Arquitecto a = new Arquitecto();
        a.setId_arquitecto(rs.getInt("id_arquitecto"));
        a.setNombre_completo(rs.getString("nombre_completo"));

        // CORRECCIÓN PARA EL ENUM (Imagen 2)
        String enfoqueStr = rs.getString("enfoque_diseno");
        if (enfoqueStr != null) {
            // Convertimos 'comercial' a 'COMERCIAL' para que Java lo reconozca
            a.setEnfoque_diseno(EnfoqueDiseno.valueOf(enfoqueStr.trim().toUpperCase()));
        }

        // CORRECCIÓN DE COLUMNA (Imagen 0d2699.jpg)
        // En tu SQL pusiste 'numero_colegiado', no 'num_colegiado'
        a.setNumero_colegiado(rs.getString("numero_colegiado"));

        a.setActivo(rs.getBoolean("activo"));
        return a;
    };

    @Override
    public List<Arquitecto> list() {
        String sql = "SELECT a.*, p.id_perfil, p.estudio_asociado FROM arquitecto a " +
                "LEFT JOIN perfil_profesional p ON a.id_arquitecto = p.id_arquitecto";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            // Usamos el mapeo básico primero
            Arquitecto a = rowMapper.mapRow(rs, rowNum);

            // Cargamos el perfil solo si existe el ID en la tabla perfil_profesional
            if (rs.getObject("id_perfil") != null) {
                PerfilProfesional p = new PerfilProfesional();
                p.setId_perfil(rs.getInt("id_perfil"));
                p.setEstudio_asociado(rs.getString("estudio_asociado"));

                // Si esta línea sigue en rojo, ve a Arquitecto.java y dale Alt+Insert -> Getter and Setter -> perfil
                a.setPerfil(p);
            }
            return a;
        });
    }

    @Override
    public Optional<Arquitecto> buscar(Integer id) {
        String sql = "SELECT * FROM arquitecto WHERE id_arquitecto = ?";
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    @Override
    public Integer crear(Arquitecto a) {
        // CORRECCIÓN: 'numero_colegiado' debe ser el nombre exacto de la tabla
        String sql = "INSERT INTO arquitecto (nombre_completo, enfoque_diseno, numero_colegiado, activo) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                a.getNombre_completo(),
                a.getEnfoque_diseno().name(), // Usar .name() para Enums
                a.getNumero_colegiado(),     // Asegúrate que este sea el getter en Arquitecto.java
                a.getActivo()
        );
    }

    @Override
    public String actualizar(Arquitecto a, Integer id) {
        // CORRECCIÓN: 'numero_colegiado' en lugar de 'num_colegiado'
        String sql = "UPDATE arquitecto SET nombre_completo = ?, numero_colegiado = ?, enfoque_diseno = ? WHERE id_arquitecto = ?";

        int res = jdbcTemplate.update(sql,
                a.getNombre_completo(),
                a.getNumero_colegiado(),
                a.getEnfoque_diseno().name(),
                id
        );
        return res == 1 ? "Éxito" : "Error";
    }

    @Override
    public String eliminar(Integer id) {
        return jdbcTemplate.update("DELETE FROM arquitecto WHERE id_arquitecto = ?", id) == 1
                ? "Eliminado" : "Error";
    }

    public Arquitecto buscarPorId(Integer id) {
        return buscar(id).orElse(null);
    }

    public List<Arquitecto> listarPaginado(int pagina, int tamaño) {
        int offset = pagina * tamaño;
        String sql = "SELECT * FROM arquitecto LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, rowMapper, tamaño, offset);
    }

    @Override
    public Integer getTotalElements() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM arquitecto", Integer.class);
    }

    @Override
    public List<Arquitecto> myPagination(int pageNumber, int pageSize) {
        return listarPaginado(pageNumber, pageSize);
    }
}