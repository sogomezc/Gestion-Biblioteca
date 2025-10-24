package cl.Duoc.Biblioteca.gestion_prestamos.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cl.Duoc.Biblioteca.gestion_prestamos.model.Alumno;
import cl.Duoc.Biblioteca.gestion_prestamos.model.Libro;
import cl.Duoc.Biblioteca.gestion_prestamos.repository.AlumnoRepository;
import cl.Duoc.Biblioteca.gestion_prestamos.repository.CarreraRepository;
import cl.Duoc.Biblioteca.gestion_prestamos.repository.LibroRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
public class TestController {
    
    private final AlumnoRepository alumnoRepository;
    private final LibroRepository libroRepository;
    private final CarreraRepository carreraRepository;
    
    @GetMapping("/estado")
    public ResponseEntity<Map<String, Object>> testConexion() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Contar registros en cada tabla
            Long totalAlumnos = alumnoRepository.countTotalAlumnos();
            Long totalLibros = libroRepository.countTotalLibros();
            Long totalCarreras = carreraRepository.count();
            
            response.put("status", "success");
            response.put("message", "Conexión a la base de datos exitosa");
            response.put("data", Map.of(
                "totalAlumnos", totalAlumnos != null ? totalAlumnos : 0,
                "totalLibros", totalLibros != null ? totalLibros : 0,
                "totalCarreras", totalCarreras != null ? totalCarreras : 0
            ));
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Error al conectar con la base de datos: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
    
    @GetMapping("/alumnos")
    public ResponseEntity<List<Alumno>> listarAlumnos() {
        try {
            List<Alumno> alumnos = alumnoRepository.findAll();
            return ResponseEntity.ok(alumnos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/libros")
    public ResponseEntity<List<Libro>> listarLibros() {
        try {
            List<Libro> libros = libroRepository.findAll();
            return ResponseEntity.ok(libros);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/libros/disponibles")
    public ResponseEntity<List<Libro>> listarLibrosDisponibles() {
        try {
            List<Libro> libros = libroRepository.findLibrosDisponibles();
            return ResponseEntity.ok(libros);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
