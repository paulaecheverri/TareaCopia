package com.ces2.clase5.repositories;

import com.ces2.clase5.models.Proyecto;
import com.ces2.clase5.models.TipoProyecto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProyectoRepositorio implements DAO<Proyecto> {

    private final JdbcTemplate jdbcTemplate;

    public ProyectoRepositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Proyecto> rowMapper = (rs, rowNum) -> {
        Proyecto p = new Proyecto();
        // Usamos los nombres de columna de tu imagen image_0976da.png
        p.setId_proyecto(rs.getInt("id_proyecto"));
        p.setNombre_proyecto(rs.getString("nombre_proyecto"));
        p.setId_arquitecto(rs.getInt("id_arquitecto"));
        p.setFecha_inicio(rs.getDate("fecha_inicio").toLocalDate());

        // Mapeo del Enum (Base de datos "edificio publico" -> Java "edificio_publico")
        String tipoBD = rs.getString("tipo_proyecto").replace(" ", "_");
        p.setTipo(TipoProyecto.valueOf(tipoBD));

        return p;
    };

    @Override
    public List<Proyecto> list() {
        // TABLA CORRECTA: proyecto_disenado
        return jdbcTemplate.query("SELECT * FROM proyecto_disenado", rowMapper);
    }

    public List<Proyecto> buscarPorArquitecto(Integer id) {
        // Filtramos por el ID del arquitecto seleccionado
        return jdbcTemplate.query("SELECT * FROM proyecto_disenado WHERE id_arquitecto = ?", rowMapper, id);
    }

    @Override
    public Integer crear(Proyecto p) {
        String sql = "INSERT INTO proyecto_disenado (id_arquitecto, nombre_proyecto, tipo_proyecto, fecha_inicio) VALUES (?, ?, ?, ?)";
        String tipoBD = p.getTipo().name().replace("_", " ");

        return jdbcTemplate.update(sql,
                p.getId_arquitecto(),
                p.getNombre_proyecto(),
                tipoBD,
                p.getFecha_inicio()
        );
    }

    @Override
    public Optional<Proyecto> buscar(Integer id) {
        return jdbcTemplate.query("SELECT * FROM proyecto_disenado WHERE id_proyecto = ?", rowMapper, id).stream().findFirst();
    }

    @Override
    public String actualizar(Proyecto p, Integer id) {
        String sql = "UPDATE proyecto_disenado SET nombre_proyecto=?, tipo_proyecto=?, fecha_inicio=? WHERE id_proyecto=?";
        String tipoBD = p.getTipo().name().replace("_", " ");
        int res = jdbcTemplate.update(sql, p.getNombre_proyecto(), tipoBD, p.getFecha_inicio(), id);
        return res == 1 ? "Ok" : "Error";
    }

    @Override
    public String eliminar(Integer id) {
        int res = jdbcTemplate.update("DELETE FROM proyecto_disenado WHERE id_proyecto = ?", id);
        return res == 1 ? "Ok" : "Error";
    }

    @Override public Integer getTotalElements() { return 0; }
    @Override public List<Proyecto> myPagination(int pageNumber, int pageSize) { return List.of(); }
}