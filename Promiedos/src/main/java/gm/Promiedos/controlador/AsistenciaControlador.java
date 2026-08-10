package gm.Promiedos.controlador;


import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Asistencia;
import gm.Promiedos.servicio.IAsistenciaServicio;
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
@RequestMapping("/api/asistencias")//El /api es para indicar que esto es una API REST y no un html
public class AsistenciaControlador {
    private static final Logger logger = LoggerFactory.getLogger(AsistenciaControlador.class);

    @Autowired
    private IAsistenciaServicio asistenciaServicio;

    @GetMapping("/partidos/{idPartido}")
    public List<Asistencia> obtenerAsistenciasPorPartido(@PathVariable int idPartido){
        List<Asistencia> asistencias = this.asistenciaServicio.listarPorPartido(idPartido);
        asistencias.forEach(asistencia -> logger.info(asistencia.toString()));
        return asistencias;
    }

    @GetMapping("/jugadores/{idJugador}")
    public List<Asistencia> obtenerAsistenciasPorJugador(@PathVariable int idJugador){
        List<Asistencia> asistencias = this.asistenciaServicio.listarPorJugador(idJugador);
        asistencias.forEach(asistencia -> logger.info(asistencia.toString()));
        return asistencias;
    }

    @PostMapping
    public ResponseEntity<Asistencia> agregarAsistencias(@Valid @RequestBody Asistencia asistencia){
        this.asistenciaServicio.guardarAsistencia(asistencia);
        return ResponseEntity.ok(asistencia);
    }

    @DeleteMapping("/{idAsistencia}")
    public ResponseEntity<Map<String, Boolean>> eliminarAsistencias(@PathVariable int idAsistencia){
        Asistencia asistencia = this.asistenciaServicio.buscarAsistenciaPorId(idAsistencia);
        if (asistencia == null){
            throw new RecursoNoEncontradoExcepcion("id de asistencia no encontrado: " + idAsistencia);
        }
        this.asistenciaServicio.eliminarAsistenciaPorId(idAsistencia);
        Map<String, Boolean> mensaje = new HashMap<>();
        mensaje.put("Asistencia eliminada", Boolean.TRUE);
        return ResponseEntity.ok(mensaje);
    }
}
