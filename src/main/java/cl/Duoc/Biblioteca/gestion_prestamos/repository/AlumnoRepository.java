package cl.Duoc.Biblioteca.gestion_prestamos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import cl.Duoc.Biblioteca.gestion_prestamos.model.Alumno;

import java.util.List;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    
    // Consulta para contar alumnos
    @Query("SELECT COUNT(a) FROM Alumno a")
    Long countTotalAlumnos();
    
    // Buscar alumnos por carrera
    List<Alumno> findByCarreraId(Long carreraId);
    
    // Buscar alumnos por apellido
     List<Alumno> findByaPaternoContainingIgnoreCase(String aPaterno);
}
