package cl.Duoc.Biblioteca.gestion_prestamos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.Duoc.Biblioteca.gestion_prestamos.repository.PrestamoRepository;
import java.util.List;
import java.util.Map;

@Service
public class PrestamoService {
    @Autowired
    private PrestamoRepository prestamoRepository;

    public List<Map<String, Object>> obtenerPrestamos() {
        return prestamoRepository.listarPrestamos();
    }

    public void crearPrestamo(Long alumnoId, Long libroId, String ejemplarId, Long empleadoId) {
        prestamoRepository.crearPrestamo(alumnoId, libroId, ejemplarId, empleadoId);
    }

    public void modificarPrestamo(Long prestamoId, java.sql.Date nuevaFechaTermino, String observacion) {
        prestamoRepository.modificarPrestamo(prestamoId, nuevaFechaTermino, observacion);
    }

    public void devolverPrestamo(Long prestamoId, java.sql.Date fechaDevolucion) {
        prestamoRepository.devolverPrestamo(prestamoId, fechaDevolucion);
    }

    public void eliminarPrestamo(Long prestamoId, String motivo) {
        prestamoRepository.eliminarPrestamo(prestamoId, motivo);
    }
}
