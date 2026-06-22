package pe.cibertec.farmacia.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.cibertec.farmacia.entidad.Cliente;
import pe.cibertec.farmacia.servicio.ClienteServicio;

@Controller
@RequestMapping("/cliente")
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("clientes", clienteServicio.listarTodos());
        model.addAttribute("titulo", "Listado de Clientes");
        return "cliente/ListadoCliente";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("titulo", "Nuevo Cliente");
        return "cliente/FormCliente";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Cliente cliente = clienteServicio.buscarPorId(id);
        model.addAttribute("cliente", cliente);
        model.addAttribute("titulo", "Editar Cliente");
        return "cliente/FormCliente";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cliente cliente, RedirectAttributes redirectAttrs) {
        String rutaRetorno = (cliente.getIdCliente() != null)
                ? "redirect:/cliente/editar/" + cliente.getIdCliente()
                : "redirect:/cliente/nuevo";
        try {
            if (cliente.getNombres() == null || cliente.getNombres().trim().isEmpty()
                    || cliente.getApellidos() == null || cliente.getApellidos().trim().isEmpty()) {
                redirectAttrs.addFlashAttribute("mensajeError", "Nombres y apellidos son obligatorios.");
                return rutaRetorno;
            }
            if (!cliente.getNombres().matches("[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+")
                    || !cliente.getApellidos().matches("[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+")) {
                redirectAttrs.addFlashAttribute("mensajeError", "Nombres y apellidos solo deben contener letras.");
                return rutaRetorno;
            }
            if (cliente.getDni() == null || !cliente.getDni().matches("[0-9]{8}")) {
                redirectAttrs.addFlashAttribute("mensajeError", "El DNI debe tener exactamente 8 dígitos numéricos.");
                return rutaRetorno;
            }
            if (cliente.getTelefono() != null && !cliente.getTelefono().isEmpty()
                    && !cliente.getTelefono().matches("[0-9]{1,15}")) {
                redirectAttrs.addFlashAttribute("mensajeError", "El teléfono solo debe contener números.");
                return rutaRetorno;
            }
            clienteServicio.guardar(cliente);
            redirectAttrs.addFlashAttribute("mensajeExito", "Cliente guardado correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Error al guardar el cliente: " + e.getMessage());
            return rutaRetorno;
        }
        return "redirect:/cliente/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirectAttrs) {
        try {
            clienteServicio.eliminar(id);
            redirectAttrs.addFlashAttribute("mensajeExito", "Cliente eliminado correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "No se puede eliminar el cliente porque tiene ventas asociadas.");
        }
        return "redirect:/cliente/listar";
    }
}
