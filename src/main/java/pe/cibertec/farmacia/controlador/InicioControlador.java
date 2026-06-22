package pe.cibertec.farmacia.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioControlador {

    @GetMapping("/")
    public String inicio() {
        return "redirect:/venta/listar";
    }

    @GetMapping("/inicio")
    public String home() {
        return "inicio";
    }
}
