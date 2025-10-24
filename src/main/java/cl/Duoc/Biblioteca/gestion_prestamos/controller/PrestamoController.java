package cl.Duoc.Biblioteca.gestion_prestamos.controller;

import cl.Duoc.Biblioteca.gestion_prestamos.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.sql.Date;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {
    
    @Autowired
    private PrestamoService prestamoService;
    
    /**
     * Lista de préstamos - MODIFICADO para mostrar solo ACTIVOS por defecto
     */
    @GetMapping
    public String listarPrestamos(
            @RequestParam(required = false, defaultValue = "ACTIVO") String filtro,
            Model model) {
        
        List<Map<String, Object>> prestamos = prestamoService.obtenerPrestamos();
        
        // Filtrar según el parámetro
        if (!"TODOS".equals(filtro)) {
            prestamos = prestamos.stream()
                .filter(p -> filtro.equals(p.get("ESTADO")))
                .toList();
        }
        
        model.addAttribute("prestamos", prestamos);
        model.addAttribute("filtroActual", filtro);
        return "prestamos/lista";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo() {
        return "prestamos/nuevo";
    }
    
    @PostMapping
    public String crearPrestamo(@RequestParam Long alumnoId,
                                @RequestParam Long libroId,
                                @RequestParam String ejemplarId,
                                @RequestParam Long empleadoId) {
        prestamoService.crearPrestamo(alumnoId, libroId, ejemplarId, empleadoId);
        // Redirige mostrando solo préstamos ACTIVOS
        return "redirect:/prestamos?filtro=ACTIVO";
    }
    
    @PostMapping("/modificar")
    public String modificarPrestamo(@RequestParam Long prestamoId,
                                    @RequestParam Date nuevaFechaTermino,
                                    @RequestParam(required = false) String observacion) {
        prestamoService.modificarPrestamo(prestamoId, nuevaFechaTermino, observacion);
        return "redirect:/prestamos?filtro=ACTIVO";
    }
    
    @PostMapping("/devolver")
    public String devolverPrestamo(@RequestParam Long prestamoId,
                                   @RequestParam String fechaDevolucion) {
        java.sql.Date fecha = java.sql.Date.valueOf(fechaDevolucion);
        prestamoService.devolverPrestamo(prestamoId, fecha);
        return "redirect:/prestamos?filtro=ACTIVO";
    }
    
    @PostMapping("/eliminar")
    public String eliminarPrestamo(@RequestParam Long prestamoId,
                                   @RequestParam String motivo) {
        prestamoService.eliminarPrestamo(prestamoId, motivo);
        return "redirect:/prestamos?filtro=ACTIVO";
    }
    
    /**
     * Ver todos los préstamos (activos y devueltos)
     */
    @GetMapping("/todos")
    public String verTodos(Model model) {
        model.addAttribute("prestamos", prestamoService.obtenerPrestamos());
        model.addAttribute("filtroActual", "TODOS");
        return "prestamos/lista";
    }
    
    /**
     * Préstamos pendientes/activos
     */
    @GetMapping("/pendientes")
    public String prestamosPendientes(Model model) {
        List<Map<String, Object>> prestamos = prestamoService.obtenerPrestamos();
        if (prestamos == null) prestamos = List.of();
        
        // Filtrar solo activos
        prestamos = prestamos.stream()
            .filter(p -> "ACTIVO".equals(p.get("ESTADO")) || "VENCIDO".equals(p.get("ESTADO")))
            .toList();
        
        model.addAttribute("prestamos", prestamos);
        model.addAttribute("filtroActual", "PENDIENTES");
        return "prestamos/lista";
    }
}