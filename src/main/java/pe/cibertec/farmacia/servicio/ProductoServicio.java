package pe.cibertec.farmacia.servicio;

import pe.cibertec.farmacia.entidad.Producto;
import java.util.List;

public interface ProductoServicio {
    List<Producto> listarTodos();
    List<Producto> listarConStock();
    Producto buscarPorId(Integer id);
    Producto guardar(Producto producto);
    void eliminar(Integer id);
}
