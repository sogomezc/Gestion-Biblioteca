package cl.Duoc.Biblioteca.gestion_prestamos.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "ALUMNO", schema = "BIBLIO_ONE")
public class Alumno {
    @Id
    @Column(name = "ALUMNOID")
    private Long alumnoId;
    
    @Column(name = "NOMBRE", nullable = false)
    private String nombre;
    
    @Column(name = "APATERNO", nullable = false)
    private String aPaterno;
    
    @Column(name = "AMATERNO", nullable = false)
    private String aMaterno;
    
    @Column(name = "GENERO")
    private String genero;
    
    @Column(name = "FECHA_NACIMIENTO")
    private LocalDate fechaNacimiento;
    
    @Column(name = "CARRERAID", nullable = false)
    private Long carreraId;
    
    @Column(name = "BLOQUEADO")
    private String bloqueado = "NO";
}
