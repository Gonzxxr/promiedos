package gm.Promiedos.servicio;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Asistencia;
import gm.Promiedos.modelo.Jugador;
import gm.Promiedos.modelo.Partido;
import gm.Promiedos.repositorio.AsistenciaRepositorio;
import gm.Promiedos.repositorio.JugadorRepositorio;
import gm.Promiedos.repositorio.PartidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsistenciaServicio implements IAsistenciaServicio{
    @Autowired
    private AsistenciaRepositorio asistenciaRepositorio;
    @Autowired
    private JugadorRepositorio jugadorRepositorio;
    @Autowired
    private PartidoRepositorio partidoRepositorio;

    @Override
    public List<Asistencia> listarPorPartido(Integer idPartido) {
        return this.asistenciaRepositorio.findByPartido_idPartido(idPartido);
    }

    @Override
    public List<Asistencia> listarPorJugador(Integer idJugador) {
        return this.asistenciaRepositorio.findByJugador_idJugador(idJugador);
    }

    @Override
    public Asistencia buscarAsistenciaPorId(Integer idAsistencia) {
        Asistencia asistencia = this.asistenciaRepositorio.findById(idAsistencia).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id de asistencia no encontrado: " + idAsistencia));
        return asistencia;
    }

    @Override
    public Asistencia guardarAsistencia(Asistencia asistencia) {
        this.partidoRepositorio.findById(asistencia.getPartido().getIdPartido()).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del partido no econtrado: " + asistencia.getPartido().getIdPartido()));
        this.jugadorRepositorio.findById(asistencia.getJugador().getIdJugador()).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del jugador no encontrado: " + asistencia.getJugador().getIdJugador()));
        return this.asistenciaRepositorio.save(asistencia);
    }

    @Override
    public void eliminarAsistenciaPorId(Integer idAsistencia) {
        this.asistenciaRepositorio.deleteById(idAsistencia);
    }
}
