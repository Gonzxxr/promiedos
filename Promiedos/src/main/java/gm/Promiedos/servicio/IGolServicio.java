package gm.Promiedos.servicio;

import gm.Promiedos.modelo.Gol;

import java.util.List;

public interface IGolServicio {
    List<Gol> listarPorPartido(Integer idPartido);
    List<Gol> listarPorJugador(Integer idJugador);
    Gol buscarGolPorId(Integer idGol);
    Gol agregarGoles(Gol gol);
    void eliminarGoles(Integer idGol);
}
