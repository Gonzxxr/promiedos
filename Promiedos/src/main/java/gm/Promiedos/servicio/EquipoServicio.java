package gm.Promiedos.servicio;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Equipo;
import gm.Promiedos.repositorio.EquipoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoServicio implements IEquipoServicio {
    @Autowired
    private EquipoRepositorio equipoRepositorio;

    @Override
    public List<Equipo> listarEquipos() {
        return this.equipoRepositorio.findAll();
    }

    @Override
    public Equipo buscarEquipoPorId(Integer id) {
        Equipo equipo = this.equipoRepositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del equipo no encontrado: " + id));
        return equipo;
    }

    @Override
    public Equipo guardarEquipo(Equipo equipo) {
        return this.equipoRepositorio.save(equipo);
    }

    @Override
    public void eliminarEquipoPorId(Integer id) {
        this.equipoRepositorio.deleteById(id);
    }
}
