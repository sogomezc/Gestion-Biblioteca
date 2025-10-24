package cl.Duoc.Biblioteca.gestion_prestamos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import cl.Duoc.Biblioteca.gestion_prestamos.service.PrestamoService;

@Controller
public class HomeController {

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("titulo", "Sistema de Gestión de Préstamos Bibliotecarios");
        model.addAttribute("mensaje", "Aplicación Spring Boot conectada a Oracle");
        model.addAttribute("prestamos", prestamoService.obtenerPrestamos());
        return "home";
    }
}
