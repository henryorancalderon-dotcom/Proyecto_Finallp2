package pe.cibertec.farmacia.servicio.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.cibertec.farmacia.entidad.DetalleVenta;
import pe.cibertec.farmacia.entidad.Producto;
import pe.cibertec.farmacia.entidad.Venta;
import pe.cibertec.farmacia.repositorio.ProductoRepositorio;
import pe.cibertec.farmacia.repositorio.VentaRepositorio;
import pe.cibertec.farmacia.servicio.VentaServicio;
import java.util.List;

@Service
@Transactional
public class VentaServicioImpl implements VentaServicio {

    @Autowired
    private VentaRepositorio ventaRepositorio;

    @Autowired
    private ProductoRepositorio productoRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Venta> listarTodas() {
        return ventaRepositorio.findAllConCliente();
    }

    @Override
    @Transactional(readOnly = true)
    public Venta buscarPorId(Integer id) {
        return ventaRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con id: " + id));
    }

    @Override
    public Venta registrarVenta(Venta venta) {
        if (venta.getDetalles() != null) {
            for (DetalleVenta detalle : venta.getDetalles()) {
                Producto producto = productoRepositorio.findById(detalle.getProducto().getIdProducto())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
                if (producto.getStock() < detalle.getCantidad()) {
                    throw new RuntimeException("Stock insuficiente para: " + producto.getNombreProducto());
                }
                producto.setStock(producto.getStock() - detalle.getCantidad());
                productoRepositorio.save(producto);
                detalle.setVenta(venta);
            }
        }
        return ventaRepositorio.save(venta);
    }

    @Override
    public void anularVenta(Integer nroVenta) {
        Venta venta = buscarPorId(nroVenta);
        venta.setEstado("Anulado");
        ventaRepositorio.save(venta);
    }
}
