package gm.Promiedos.servicio;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Equipo;
import gm.Promiedos.modelo.Jugador;
import gm.Promiedos.repositorio.EquipoRepositorio;
import gm.Promiedos.repositorio.JugadorRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JugadorServicio implements IJugadorServicio{
    @Autowired
    private JugadorRepositorio jugadorRepositorio;
    @Autowired
    private EquipoRepositorio equipoRepositorio;

    @Override
    public List<Jugador> listarJugadores() {
        return this.jugadorRepositorio.findAll();
    }

    @Override
    public List<Jugador> listarPorEquipo(Integer idEquipo) {
        return this.jugadorRepositorio.findByEquipo_IdEquipo(idEquipo);
    }

    @Override
    public Jugador obtenerJugadorPorId(Integer idJugador) {
        Jugador jugador = this.jugadorRepositorio.findById(idJugador).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del jugador no encontrado: " + idJugador));
        return jugador;
    }

    @Override
    public Jugador guardarJugador(Jugador jugador) {
        this.equipoRepositorio.findById(jugador.getEquipo().getIdEquipo()).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del equipo no encontrado: " + jugador.getEquipo().getIdEquipo()));
        return this.jugadorRepositorio.save(jugador);
    }

    @Override
    public void eliminarJugadorPorId(Integer idJugador) {
        this.jugadorRepositorio.deleteById(idJugador);
    }
}
