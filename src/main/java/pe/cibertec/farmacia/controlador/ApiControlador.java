package pe.cibertec.farmacia.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.cibertec.farmacia.entidad.Producto;
import pe.cibertec.farmacia.servicio.ProductoServicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @GetMapping("/productos")
    public List<Map<String, Object>> getProductos() {
        List<Producto> productos = productoServicio.listarConStock();
        List<Map<String, Object>> resultado = new ArrayList<>();

        for (Producto p : productos) {
            Map<String, Object> item = new HashMap<>();
            item.put("idProducto",     p.getIdProducto());
            item.put("nombreProducto", p.getNombreProducto());
            item.put("precioUnitario", p.getPrecioUnitario());
            item.put("stock",          p.getStock());
            resultado.add(item);
        }
        return resultado;
    }
}
