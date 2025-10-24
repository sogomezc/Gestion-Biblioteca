package cl.Duoc.Biblioteca.gestion_prestamos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "LIBRO", schema = "BIBLIO_ONE")
public class Libro {
    @Id
    @Column(name = "LIBROID")
    private Long libroId;
    
    @Column(name = "NOMBRE_LIBRO", nullable = false)
    private String nombreLibro;
    
    @Column(name = "PUBLICACION", nullable = false)
    private Integer publicacion;
    
    @Column(name = "PAGINAS", nullable = false)
    private Integer paginas;
    
    @Column(name = "PRECIO")
    private Double precio;
    
    @Column(name = "EDITORIALID")
    private Long editorialId;
    
    @Column(name = "AREA_TEMATICA")
    private String areaTematica = "General";
    
    @Column(name = "STOCK_DISPONIBLE")
    private Integer stockDisponible = 5;
}
