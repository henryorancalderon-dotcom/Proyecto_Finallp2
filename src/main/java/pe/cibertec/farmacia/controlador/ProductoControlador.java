package pe.cibertec.farmacia.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.cibertec.farmacia.entidad.Producto;
import pe.cibertec.farmacia.servicio.CategoriaServicio;
import pe.cibertec.farmacia.servicio.ProductoServicio;

@Controller
@RequestMapping("/producto")
public class ProductoControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private CategoriaServicio categoriaServicio;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("productos", productoServicio.listarTodos());
        model.addAttribute("titulo", "Listado de Productos");
        return "producto/ListadoProducto";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaServicio.listarTodas());
        model.addAttribute("titulo", "Nuevo Producto");
        return "producto/FormProducto";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Producto producto = productoServicio.buscarPorId(id);
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaServicio.listarTodas());
        model.addAttribute("titulo", "Editar Producto");
        return "producto/FormProducto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto, RedirectAttributes redirectAttrs) {
        String rutaRetorno = (producto.getIdProducto() != null)
                ? "redirect:/producto/editar/" + producto.getIdProducto()
                : "redirect:/producto/nuevo";
        try {
            if (producto.getNombreProducto() == null || producto.getNombreProducto().trim().isEmpty()) {
                redirectAttrs.addFlashAttribute("mensajeError", "El nombre del producto es obligatorio.");
                return rutaRetorno;
            }
            if (producto.getCategoria() == null || producto.getCategoria().getIdCategoria() == null) {
                redirectAttrs.addFlashAttribute("mensajeError", "Debe seleccionar una categoría.");
                return rutaRetorno;
            }
            if (producto.getPrecioUnitario() == null || producto.getPrecioUnitario().signum() <= 0) {
                redirectAttrs.addFlashAttribute("mensajeError", "El precio unitario debe ser un número mayor a 0.");
                return rutaRetorno;
            }
            if (producto.getStock() == null || producto.getStock() < 0) {
                redirectAttrs.addFlashAttribute("mensajeError", "El stock debe ser un número entero mayor o igual a 0.");
                return rutaRetorno;
            }
            productoServicio.guardar(producto);
            redirectAttrs.addFlashAttribute("mensajeExito", "Producto guardado correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Error al guardar el producto: " + e.getMessage());
            return rutaRetorno;
        }
        return "redirect:/producto/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirectAttrs) {
        try {
            productoServicio.eliminar(id);
            redirectAttrs.addFlashAttribute("mensajeExito", "Producto eliminado correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "No se puede eliminar el producto.");
        }
        return "redirect:/producto/listar";
    }
}
