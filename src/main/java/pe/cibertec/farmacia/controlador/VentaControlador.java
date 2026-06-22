package pe.cibertec.farmacia.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.cibertec.farmacia.entidad.*;
import pe.cibertec.farmacia.repositorio.DetalleVentaRepositorio;
import pe.cibertec.farmacia.servicio.ClienteServicio;
import pe.cibertec.farmacia.servicio.ProductoServicio;
import pe.cibertec.farmacia.servicio.VentaServicio;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/venta")
public class VentaControlador {

    @Autowired
    private VentaServicio ventaServicio;

    @Autowired
    private ClienteServicio clienteServicio;

    @Autowired
    private ProductoServicio productoServicio;

    @Autowired
    private DetalleVentaRepositorio detalleVentaRepositorio;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("ventas", ventaServicio.listarTodas());
        model.addAttribute("titulo", "Listado de Ventas");
        return "venta/ListadoVenta";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("clientes", clienteServicio.listarTodos());
        model.addAttribute("productos", productoServicio.listarConStock());
        model.addAttribute("titulo", "Nueva Venta");
        return "venta/FormVenta";
    }

    @PostMapping("/registrar")
    public String registrar(
            @RequestParam Integer idCliente,
            @RequestParam String tipoComprobante,
            @RequestParam(required = false) List<Integer> idProductos,
            @RequestParam(required = false) List<Integer> cantidades,
            RedirectAttributes redirectAttrs) {
        try {
            if (idProductos == null || idProductos.isEmpty() || cantidades == null || cantidades.isEmpty()) {
                redirectAttrs.addFlashAttribute("mensajeError", "Debe agregar al menos un producto a la venta.");
                return "redirect:/venta/nuevo";
            }
            if (idProductos.size() != cantidades.size()) {
                redirectAttrs.addFlashAttribute("mensajeError", "Los datos de productos enviados son inconsistentes.");
                return "redirect:/venta/nuevo";
            }
            if (!Arrays.asList("Boleta", "Factura", "Ticket").contains(tipoComprobante)) {
                redirectAttrs.addFlashAttribute("mensajeError", "Tipo de comprobante inválido.");
                return "redirect:/venta/nuevo";
            }

            Venta venta = new Venta();
            Cliente cliente = clienteServicio.buscarPorId(idCliente);
            venta.setCliente(cliente);
            venta.setFechaVenta(LocalDate.now());
            venta.setTipoComprobante(tipoComprobante);
            venta.setEstado("Activo");

            List<DetalleVenta> detalles = new ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;
            List<Integer> idsVistos = new ArrayList<>();

            for (int i = 0; i < idProductos.size(); i++) {
                Integer idProducto = idProductos.get(i);
                int cantidad = cantidades.get(i);
                if (idProducto == null || cantidad <= 0) continue;
                if (idsVistos.contains(idProducto)) {
                    redirectAttrs.addFlashAttribute("mensajeError", "No puede registrar el mismo producto en varias filas.");
                    return "redirect:/venta/nuevo";
                }
                idsVistos.add(idProducto);

                Producto producto = productoServicio.buscarPorId(idProducto);

                DetalleVenta detalle = new DetalleVenta();
                detalle.setProducto(producto);
                detalle.setCantidad(cantidad);
                detalle.setPrecioUnitario(producto.getPrecioUnitario());
                BigDecimal subtotal = producto.getPrecioUnitario().multiply(BigDecimal.valueOf(cantidad));
                detalle.setSubtotal(subtotal);
                total = total.add(subtotal);
                detalles.add(detalle);
            }

            if (detalles.isEmpty()) {
                redirectAttrs.addFlashAttribute("mensajeError", "Debe agregar al menos un producto válido a la venta.");
                return "redirect:/venta/nuevo";
            }

            venta.setTotal(total);
            venta.setDetalles(detalles);
            ventaServicio.registrarVenta(venta);
            redirectAttrs.addFlashAttribute("mensajeExito", "Venta registrada correctamente. N° " + venta.getNroVenta());
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Error al registrar venta: " + e.getMessage());
            return "redirect:/venta/nuevo";
        }
        return "redirect:/venta/listar";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Integer id, Model model) {
        Venta venta = ventaServicio.buscarPorId(id);
        List<DetalleVenta> detalles = detalleVentaRepositorio.findByNroVenta(id);
        model.addAttribute("venta", venta);
        model.addAttribute("detalles", detalles);
        model.addAttribute("titulo", "Detalle de Venta N° " + id);
        return "venta/DetalleVenta";
    }

    @GetMapping("/anular/{id}")
    public String anular(@PathVariable Integer id, RedirectAttributes redirectAttrs) {
        try {
            ventaServicio.anularVenta(id);
            redirectAttrs.addFlashAttribute("mensajeExito", "Venta N° " + id + " anulada correctamente.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("mensajeError", "Error al anular la venta.");
        }
        return "redirect:/venta/listar";
    }
}
