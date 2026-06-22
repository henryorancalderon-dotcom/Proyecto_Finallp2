package pe.cibertec.farmacia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.cibertec.farmacia.entidad.Producto;
import java.util.List;

@Repository
public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {

    @Query("SELECT p FROM Producto p JOIN FETCH p.categoria WHERE p.stock > 0 ORDER BY p.nombreProducto")
    List<Producto> findProductosConStock();

    @Query("SELECT p FROM Producto p JOIN FETCH p.categoria ORDER BY p.nombreProducto")
    List<Producto> findAllConCategoria();
}
