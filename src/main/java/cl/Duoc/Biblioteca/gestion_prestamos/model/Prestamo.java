package cl.Duoc.Biblioteca.gestion_prestamos.model;

public class Prestamo {
    private Long prestamoid;
    private Long alumnoid;
    private String alumno;
    private String nombreLibro;
    private String ejemplarid;
    private String fechaInicio;
    private String fechaTermino;
    private String fechaEntrega;
    private String estado;
    private Integer diasAtraso;

    // Getters y setters
    public Long getPrestamoid() { return prestamoid; }
    public void setPrestamoid(Long prestamoid) { this.prestamoid = prestamoid; }
    public Long getAlumnoid() { return alumnoid; }
    public void setAlumnoid(Long alumnoid) { this.alumnoid = alumnoid; }
    public String getAlumno() { return alumno; }
    public void setAlumno(String alumno) { this.alumno = alumno; }
    public String getNombreLibro() { return nombreLibro; }
    public void setNombreLibro(String nombreLibro) { this.nombreLibro = nombreLibro; }
    public String getEjemplarid() { return ejemplarid; }
    public void setEjemplarid(String ejemplarid) { this.ejemplarid = ejemplarid; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getFechaTermino() { return fechaTermino; }
    public void setFechaTermino(String fechaTermino) { this.fechaTermino = fechaTermino; }
    public String getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(String fechaEntrega) { this.fechaEntrega = fechaEntrega; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Integer getDiasAtraso() { return diasAtraso; }
    public void setDiasAtraso(Integer diasAtraso) { this.diasAtraso = diasAtraso; }
}
