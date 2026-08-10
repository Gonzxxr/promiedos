package gm.Promiedos.servicio;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Gol;
import gm.Promiedos.modelo.Jugador;
import gm.Promiedos.modelo.Partido;
import gm.Promiedos.repositorio.GolRepositorio;
import gm.Promiedos.repositorio.JugadorRepositorio;
import gm.Promiedos.repositorio.PartidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GolServicio implements IGolServicio{
    @Autowired
    private GolRepositorio golRepositorio;
    @Autowired
    private PartidoRepositorio partidoRepositorio;
    @Autowired
    private JugadorRepositorio jugadorRepositorio;

    @Override
    public List<Gol> listarPorPartido(Integer idPartido) {
        return this.golRepositorio.findByPartido_idPartido(idPartido);
    }

    @Override
    public List<Gol> listarPorJugador(Integer idJugador) {
        return this.golRepositorio.findByJugador_idJugador(idJugador);
    }

    @Override
    public Gol buscarGolPorId(Integer idGol) {
        Gol gol = this.golRepositorio.findById(idGol).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del gol no encontrado: " + idGol));
        return gol;
    }

    @Override
    public Gol agregarGoles(Gol gol) {
        this.partidoRepositorio.findById(gol.getPartido().getIdPartido()).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del partido no econtrado: " + gol.getPartido().getIdPartido()));
        this.jugadorRepositorio.findById(gol.getJugador().getIdJugador()).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del jugador no encontrado: " + gol.getJugador().getIdJugador()));
        return this.golRepositorio.save(gol);
    }

    @Override
    public void eliminarGoles(Integer idGol) {
        this.golRepositorio.deleteById(idGol);
    }
}
