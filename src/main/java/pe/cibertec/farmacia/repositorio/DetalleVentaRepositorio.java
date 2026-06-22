package pe.cibertec.farmacia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.cibertec.farmacia.entidad.DetalleVenta;
import java.util.List;

@Repository
public interface DetalleVentaRepositorio extends JpaRepository<DetalleVenta, Integer> {

    @Query("SELECT d FROM DetalleVenta d JOIN FETCH d.producto JOIN FETCH d.venta WHERE d.venta.nroVenta = :nroVenta")
    List<DetalleVenta> findByNroVenta(Integer nroVenta);
}
