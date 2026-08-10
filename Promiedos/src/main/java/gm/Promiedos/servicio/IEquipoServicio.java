package gm.Promiedos.servicio;

import gm.Promiedos.modelo.Equipo;

import java.util.List;

public interface IEquipoServicio {
    List<Equipo> listarEquipos();
    Equipo buscarEquipoPorId(Integer id);
    Equipo guardarEquipo(Equipo equipo);
    void eliminarEquipoPorId(Integer id);

}
