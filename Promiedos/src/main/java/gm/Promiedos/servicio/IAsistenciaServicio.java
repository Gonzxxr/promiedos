package gm.Promiedos.servicio;

import gm.Promiedos.modelo.Asistencia;

import java.util.List;

public interface IAsistenciaServicio {
    List<Asistencia> listarPorPartido(Integer idPartido);
    List<Asistencia> listarPorJugador(Integer idJugador);
    Asistencia buscarAsistenciaPorId(Integer idAsistencia);
    Asistencia guardarAsistencia(Asistencia asistencia);
    void eliminarAsistenciaPorId(Integer idAsistencia);
}
