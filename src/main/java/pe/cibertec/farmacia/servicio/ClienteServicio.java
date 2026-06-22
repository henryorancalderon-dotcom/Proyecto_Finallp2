package pe.cibertec.farmacia.servicio;

import pe.cibertec.farmacia.entidad.Cliente;
import java.util.List;

public interface ClienteServicio {
    List<Cliente> listarTodos();
    Cliente buscarPorId(Integer id);
    Cliente guardar(Cliente cliente);
    void eliminar(Integer id);
}
