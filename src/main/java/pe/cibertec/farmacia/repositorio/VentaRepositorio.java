package pe.cibertec.farmacia.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.cibertec.farmacia.entidad.Venta;
import java.util.List;

@Repository
public interface VentaRepositorio extends JpaRepository<Venta, Integer> {

    @Query("SELECT v FROM Venta v JOIN FETCH v.cliente ORDER BY v.fechaVenta DESC, v.nroVenta DESC")
    List<Venta> findAllConCliente();
}
