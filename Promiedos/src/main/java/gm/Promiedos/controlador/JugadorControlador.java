package gm.Promiedos.controlador;


import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Jugador;
import gm.Promiedos.servicio.IJugadorServicio;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorControlador {
    private static final Logger logger = LoggerFactory.getLogger(JugadorControlador.class);

    @Autowired
    private IJugadorServicio jugadorServicio;

    @GetMapping
    public List<Jugador> obtenerJugadores(){
        List<Jugador> jugadores = this.jugadorServicio.listarJugadores();
        logger.info("Jugadores obtenidos: ");
        jugadores.forEach(jugador -> logger.info(jugador.toString()));
        return jugadores;
    }

    @GetMapping("/equipos/{idEquipo}")
    public List<Jugador> obtenerJugadoresPorEquipo(@PathVariable int idEquipo){
        List<Jugador> jugadoresEquipo = this.jugadorServicio.listarPorEquipo(idEquipo);
        logger.info("Los jugadores del equipo con id = " + idEquipo + "son: ");
        jugadoresEquipo.forEach(jugador -> logger.info(jugador.toString()));
        return jugadoresEquipo;
    }

    @GetMapping("/{idJugador}")
    public ResponseEntity<Jugador> obtenerJugadorPorId(@PathVariable int idJugador){
        Jugador jugador = this.jugadorServicio.obtenerJugadorPorId(idJugador);
        if (jugador!=null){
            return ResponseEntity.ok(jugador);
        }
        else{
            throw new RecursoNoEncontradoExcepcion("Id de jugador no encontrado: " + idJugador);
        }
    }
    @PostMapping
    public ResponseEntity<Jugador> guardarJugador(@Valid @RequestBody Jugador jugadorRecibido){
        this.jugadorServicio.guardarJugador(jugadorRecibido);
        return ResponseEntity.ok(jugadorRecibido);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Jugador> actualizarJugador(@PathVariable int id, @Valid @RequestBody Jugador jugadorRecibido){
        Jugador jugador = this.jugadorServicio.obtenerJugadorPorId(id);
        if (jugador == null){
            throw new RecursoNoEncontradoExcepcion("Id de jugador no encontrado: " + id);
        }
        jugador.setNombreJugador(jugadorRecibido.getNombreJugador());
        jugador.setApellidoJugador(jugadorRecibido.getApellidoJugador());
        jugador.setDorsal(jugadorRecibido.getDorsal());
        jugador.setPosicion(jugadorRecibido.getPosicion());
        jugador.setEquipo(jugadorRecibido.getEquipo());
        this.jugadorServicio.guardarJugador(jugador);
        return ResponseEntity.ok(jugador);
    }

    @DeleteMapping("/{idJugador}")
    public ResponseEntity<Map<String, Boolean>> eliminarJugadorPorId(@PathVariable int idJugador){
        Jugador jugador = this.jugadorServicio.obtenerJugadorPorId(idJugador);
        if (jugador == null){
            throw new RecursoNoEncontradoExcepcion("Id de jugador no encontrado: " + idJugador);
        }
        this.jugadorServicio.eliminarJugadorPorId(idJugador);
        Map<String, Boolean> mensaje = new HashMap<>();
        mensaje.put("Jugador eliminado", Boolean.TRUE);
        return ResponseEntity.ok(mensaje);
    }
}
