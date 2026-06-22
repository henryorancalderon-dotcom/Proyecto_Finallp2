package pe.cibertec.farmacia.servicio.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.cibertec.farmacia.entidad.Categoria;
import pe.cibertec.farmacia.repositorio.CategoriaRepositorio;
import pe.cibertec.farmacia.servicio.CategoriaServicio;
import java.util.List;

@Service
@Transactional
public class CategoriaServicioImpl implements CategoriaServicio {

    @Autowired
    private CategoriaRepositorio categoriaRepositorio;

    @Override
    @Transactional(readOnly = true)
    public List<Categoria> listarTodas() {
        return categoriaRepositorio.findAll();
    }
}
