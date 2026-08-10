package gm.Promiedos.controlador;

import gm.Promiedos.DTO.TablaPosicionesDTO;
import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Partido;
import gm.Promiedos.modelo.ResultadoPedido;
import gm.Promiedos.servicio.IPartidoServicio;
import jakarta.servlet.http.Part;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/partidos")
public class PartidoControlador {
    private static final Logger logger = LoggerFactory.getLogger(PartidoControlador.class);

    @Autowired
    private IPartidoServicio partidoServicio;

    @GetMapping
    public List<Partido> obtenerPartidos(){
        List<Partido> partidos = this.partidoServicio.listarPartidos();
        partidos.forEach(partido -> logger.info(partido.toString()));
        return partidos;
    }

    @GetMapping("/{idPartido}")
    public ResponseEntity<Partido> obtenerPartidoPorId(@PathVariable int idPartido){
        Partido partido = this.partidoServicio.obtenerPartidoPorId(idPartido);
        if (partido!=null){
            return ResponseEntity.ok(partido);
        }
        else{
            throw new RecursoNoEncontradoExcepcion("Id de partido no encontrado: " + idPartido);
        }
    }

    @PutMapping("/{idPartido}/resultado")
    public ResponseEntity<Partido> actualizarPartido(@PathVariable int idPartido, @Valid @RequestBody ResultadoPedido resultado){
        Partido partido = this.partidoServicio.obtenerPartidoPorId(idPartido);
        if (partido == null){
            throw new RecursoNoEncontradoExcepcion("id de partido no encontrado: " + idPartido);
        }
        this.partidoServicio.actualizarResultado(partido.getIdPartido(), resultado.getGolesLocal(), resultado.getGolesVisitante());
        return ResponseEntity.ok(partido);
    }

    @PutMapping("/{idPartido}")
    public ResponseEntity<Partido> editarPartido(@PathVariable int idPartido, @Valid @RequestBody Partido partidoRecibido){
        Partido partido = this.partidoServicio.obtenerPartidoPorId(idPartido);
        if (partido == null){
            throw new RecursoNoEncontradoExcepcion("id de partido no encontrado: " + idPartido);
        }
        partido.setEquipoLocal(partidoRecibido.getEquipoLocal());
        partido.setEquipoVisitante(partidoRecibido.getEquipoVisitante());
        partido.setGolesLocal(partidoRecibido.getGolesLocal());
        partido.setGolesVisitante(partidoRecibido.getGolesVisitante());
        partido.setFecha(partidoRecibido.getFecha());
        partido.setEstadoPartido(partidoRecibido.getEstadoPartido());
        this.partidoServicio.agregarPartido(partido);
        return ResponseEntity.ok(partido);
    }

    @PostMapping
    public ResponseEntity<Partido> agregarPartido(@Valid @RequestBody Partido partido){
        this.partidoServicio.agregarPartido(partido);
        return ResponseEntity.ok(partido);
    }

    @DeleteMapping("/{idPartido}")
    public ResponseEntity<Map<String, Boolean>> eliminarPartidoPorId(@PathVariable int idPartido){
        Partido partido = this.partidoServicio.obtenerPartidoPorId(idPartido);
        if (partido == null){
            throw new RecursoNoEncontradoExcepcion("id de partido no encontrado: " + idPartido);
        }
        this.partidoServicio.eliminarPartidoPorId(idPartido);
        Map<String, Boolean> mensaje = new HashMap<>();
        mensaje.put("Partido eliminado", Boolean.TRUE);
        return ResponseEntity.ok(mensaje);
    }

    @GetMapping("/tabla-posiciones")
    public ResponseEntity<List<TablaPosicionesDTO>> obtenerTablaPosiciones() {
        List<TablaPosicionesDTO> tablaPosiciones = this.partidoServicio.calcularTablaPosiciones();
        return ResponseEntity.ok(tablaPosiciones);
    }
}
