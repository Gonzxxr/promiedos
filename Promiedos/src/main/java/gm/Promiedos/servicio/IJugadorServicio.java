package gm.Promiedos.servicio;

import gm.Promiedos.modelo.Jugador;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IJugadorServicio {
    List<Jugador> listarJugadores();
    List<Jugador> listarPorEquipo(Integer idEquipo);
    Jugador obtenerJugadorPorId(Integer idJugador);
    Jugador guardarJugador(Jugador jugador);
    void eliminarJugadorPorId(Integer idJugador);
}
