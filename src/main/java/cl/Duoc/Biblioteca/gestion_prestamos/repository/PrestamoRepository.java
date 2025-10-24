package cl.Duoc.Biblioteca.gestion_prestamos.repository;

import cl.Duoc.Biblioteca.gestion_prestamos.model.Prestamo;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.ColumnMapRowMapper;
import oracle.jdbc.OracleTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PrestamoRepository {
    
    private static final Logger logger = LoggerFactory.getLogger(PrestamoRepository.class);
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Map<String, Object>> listarPrestamos() {
        try {
            logger.info("=== INICIANDO LISTADO DE PRÉSTAMOS ===");
            
            SimpleJdbcCall jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withCatalogName("PKG_GESTION_PRESTAMOS")
                .withProcedureName("listar_prestamos")
                .declareParameters(
                    new SqlParameter("p_alumno_id", Types.NUMERIC),
                    new SqlParameter("p_estado", Types.VARCHAR),
                    new SqlOutParameter("p_result", OracleTypes.CURSOR, new ColumnMapRowMapper())
                );
            
            // Crear mapa de parámetros explícito
            Map<String, Object> params = new HashMap<>();
            params.put("p_alumno_id", null);
            params.put("p_estado", "TODOS");
            
            logger.info("Parámetros: p_alumno_id={}, p_estado={}", null, "TODOS");
            
            Map<String, Object> result = jdbcCall.execute(params);
            
            List<Map<String, Object>> prestamos = (List<Map<String, Object>>) result.get("p_result");
            
            logger.info("Préstamos obtenidos: {}", prestamos != null ? prestamos.size() : 0);
            
            if (prestamos != null && !prestamos.isEmpty()) {
                logger.info("Primer préstamo: {}", prestamos.get(0));
            } else {
                logger.warn("¡NO SE OBTUVIERON PRÉSTAMOS!");
            }
            
            return prestamos;
            
        } catch (Exception e) {
            logger.error("ERROR al listar préstamos: ", e);
            throw new RuntimeException("Error al listar préstamos", e);
        }
    }

    public void crearPrestamo(Long alumnoId, Long libroId, String ejemplarId, Long empleadoId) {
        try {
            logger.info("=== CREANDO NUEVO PRÉSTAMO ===");
            logger.info("Parámetros: alumnoId={}, libroId={}, ejemplarId={}, empleadoId={}", 
                       alumnoId, libroId, ejemplarId, empleadoId);
            
            String sql = "CALL PKG_GESTION_PRESTAMOS.crear_prestamo(?, ?, ?, ?)";
            jdbcTemplate.update(sql, alumnoId, libroId, ejemplarId, empleadoId);
            
            logger.info("✅ Préstamo creado exitosamente");
            
        } catch (Exception e) {
            logger.error("❌ ERROR al crear préstamo: ", e);
            throw new RuntimeException("Error al crear préstamo: " + e.getMessage(), e);
        }
    }

    public void modificarPrestamo(Long prestamoId, java.sql.Date nuevaFechaTermino, String observacion) {
        try {
            logger.info("=== MODIFICANDO PRÉSTAMO ===");
            logger.info("PrestamoId={}, NuevaFechaTermino={}, Observacion={}", 
                       prestamoId, nuevaFechaTermino, observacion);
            
            String sql = "CALL PKG_GESTION_PRESTAMOS.modificar_prestamo(?, ?, ?)";
            jdbcTemplate.update(sql, prestamoId, nuevaFechaTermino, observacion);
            
            logger.info("✅ Préstamo modificado exitosamente");
            
        } catch (Exception e) {
            logger.error("❌ ERROR al modificar préstamo: ", e);
            throw new RuntimeException("Error al modificar préstamo: " + e.getMessage(), e);
        }
    }

    public void devolverPrestamo(Long prestamoId, java.sql.Date fechaDevolucion) {
        try {
            logger.info("=== DEVOLVIENDO PRÉSTAMO ===");
            logger.info("PrestamoId={}, FechaDevolucion={}", prestamoId, fechaDevolucion);
            
            String sql = "CALL PKG_GESTION_PRESTAMOS.devolver_prestamo(?, ?)";
            jdbcTemplate.update(sql, prestamoId, fechaDevolucion);
            
            logger.info("✅ Préstamo devuelto exitosamente");
            
        } catch (Exception e) {
            logger.error("❌ ERROR al devolver préstamo: ", e);
            throw new RuntimeException("Error al devolver préstamo: " + e.getMessage(), e);
        }
    }

    public void eliminarPrestamo(Long prestamoId, String motivo) {
        try {
            logger.info("=== ELIMINANDO PRÉSTAMO ===");
            logger.info("PrestamoId={}, Motivo={}", prestamoId, motivo);
            
            String sql = "CALL PKG_GESTION_PRESTAMOS.eliminar_prestamo(?, ?)";
            jdbcTemplate.update(sql, prestamoId, motivo);
            
            logger.info("✅ Préstamo eliminado exitosamente");
            
        } catch (Exception e) {
            logger.error("❌ ERROR al eliminar préstamo: ", e);
            throw new RuntimeException("Error al eliminar préstamo: " + e.getMessage(), e);
        }
    }
}