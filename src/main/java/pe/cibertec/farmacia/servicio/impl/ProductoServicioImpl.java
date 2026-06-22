package pe.cibertec.farmacia.servicio.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.cibertec.farmacia.entidad.Producto;
import pe.cibertec.farmacia.repositorio.ProductoRepositorio;
import pe.cibertec.farmacia.servicio.ProductoServicio;
import java.util.List;

@Service
@Transactional
public class ProductoServicioImpl implements ProductoServicio {

    @Autowired
    private ProductoRepositorio productoRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        return productoRepositorio.findAllConCategoria();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarConStock() {
        return productoRepositorio.findProductosConStock();
    }

    @Override
    @Transactional(readOnly = true)
    public Producto buscarPorId(Integer id) {
        return productoRepositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepositorio.save(producto);
    }

    @Override
    public void eliminar(Integer id) {
        productoRepositorio.deleteById(id);
    }
}
