package cl.Duoc.Biblioteca.gestion_prestamos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.Duoc.Biblioteca.gestion_prestamos.model.Carrera;

@Repository
public interface CarreraRepository extends JpaRepository<Carrera, Long> {
}
