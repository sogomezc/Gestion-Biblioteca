package cl.Duoc.Biblioteca.gestion_prestamos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import cl.Duoc.Biblioteca.gestion_prestamos.model.Libro;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    @Query("SELECT COUNT(l) FROM Libro l")
    Long countTotalLibros();
    
    // Buscar libros por área temática
    List<Libro> findByAreaTematicaContainingIgnoreCase(String areaTematica);
    
    // Buscar libros por nombre
    List<Libro> findByNombreLibroContainingIgnoreCase(String nombre);
    
    // Libros con stock disponible
    @Query("SELECT l FROM Libro l WHERE l.stockDisponible > 0")
    List<Libro> findLibrosDisponibles();
}
