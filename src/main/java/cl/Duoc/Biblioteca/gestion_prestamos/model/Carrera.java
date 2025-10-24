package cl.Duoc.Biblioteca.gestion_prestamos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "CARRERA", schema = "BIBLIO_ONE")
public class Carrera {
    @Id
    @Column(name = "CARRERAID")
    private Long carreraId;
    
    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;
    
    @Column(name = "ESCUELAID", nullable = false)
    private Long escuelaId;
}
