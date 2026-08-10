package gm.Promiedos.controlador;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Gol;
import gm.Promiedos.servicio.IGolServicio;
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
@RequestMapping("/api/goles")
public class GolControlador {
    private static final Logger logger = LoggerFactory.getLogger(GolControlador.class);

    @Autowired
    private IGolServicio golServicio;

    @GetMapping("/partidos/{idPartido}")
    public List<Gol> obtenerGolesPorPartido(@PathVariable int idPartido){
        List<Gol> golesPartido = this.golServicio.listarPorPartido(idPartido);
        golesPartido.forEach(gol -> logger.info(gol.toString()));
        return golesPartido;
    }

    @GetMapping("/jugadores/{idJugador}")
    public List<Gol> obtenerGolesPorJugador(@PathVariable int idJugador){
        List<Gol> golesJugador = this.golServicio.listarPorJugador(idJugador);
        golesJugador.forEach(gol -> logger.info(gol.toString()));
        return golesJugador;
    }

    @PostMapping
    public ResponseEntity<Gol> agregarGoles(@Valid @RequestBody Gol gol){
        this.golServicio.agregarGoles(gol);
        return ResponseEntity.ok(gol);
    }

    @DeleteMapping("/{idGol}")
    public ResponseEntity<Map<String, Boolean>> eliminarGoles(@PathVariable int idGol){
        Gol gol = this.golServicio.buscarGolPorId(idGol);
        if (gol == null){
            throw new RecursoNoEncontradoExcepcion("id de gol no encontrado: " + idGol);
        }
        this.golServicio.eliminarGoles(idGol);
        Map<String, Boolean> mensaje = new HashMap<>();
        mensaje.put("Goles eliminados", Boolean.TRUE);
        return ResponseEntity.ok(mensaje);
    }


}
