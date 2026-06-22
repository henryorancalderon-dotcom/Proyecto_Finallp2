package pe.cibertec.farmacia.servicio;

import pe.cibertec.farmacia.entidad.Venta;
import java.util.List;

public interface VentaServicio {
    List<Venta> listarTodas();
    Venta buscarPorId(Integer id);
    Venta registrarVenta(Venta venta);
    void anularVenta(Integer nroVenta);
}
