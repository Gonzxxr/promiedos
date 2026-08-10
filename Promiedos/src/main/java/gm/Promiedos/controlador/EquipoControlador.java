package gm.Promiedos.controlador;

import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Equipo;
import gm.Promiedos.servicio.IEquipoServicio;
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
@RequestMapping("/api/equipos")
public class EquipoControlador {
    private static final Logger logger = LoggerFactory.getLogger(EquipoControlador.class);

    @Autowired
    private IEquipoServicio equipoServicio;

    @GetMapping
    public List<Equipo> obtenerEquipos(){
        List<Equipo> equipos = this.equipoServicio.listarEquipos();
        logger.info("Equipos obtenidos: ");
        equipos.forEach(equipo -> logger.info(equipo.toString()));
        return equipos;
    }

    @GetMapping("/{idEquipo}")
    public ResponseEntity<Equipo> obtenerEquipoPorId(@PathVariable int idEquipo){
        Equipo equipo = this.equipoServicio.buscarEquipoPorId(idEquipo);
        if (equipo != null){
            return ResponseEntity.ok(equipo);
        }
        else{
            throw new RecursoNoEncontradoExcepcion("No se encontro el id del equipo: " + idEquipo);
        }
    }

    @PostMapping
    public ResponseEntity<Equipo> guardarEquipo(@Valid @RequestBody Equipo equipoRecibido){
        this.equipoServicio.guardarEquipo(equipoRecibido);
        return ResponseEntity.ok(equipoRecibido);
    }

    @PutMapping("/{idEquipo}")
    public ResponseEntity<Equipo> actualizarEquipo(@PathVariable int idEquipo, @Valid @RequestBody Equipo equipoRecibido){
        Equipo equipo = this.equipoServicio.buscarEquipoPorId(idEquipo);
        if(equipo == null){
            throw new RecursoNoEncontradoExcepcion("Equipo no encontrado: " + idEquipo);
        }
        equipo.setCiudadEquipo(equipoRecibido.getCiudadEquipo());
        equipo.setNombreEquipo(equipoRecibido.getNombreEquipo());
        this.equipoServicio.guardarEquipo(equipo);
        return ResponseEntity.ok(equipo);
    }

    @DeleteMapping("/{idEquipo}")
    public ResponseEntity<Map<String, Boolean>> eliminarEquipoPorId(@PathVariable int idEquipo){
        Equipo equipo = this.equipoServicio.buscarEquipoPorId(idEquipo);
        if (equipo == null){
            throw new RecursoNoEncontradoExcepcion("Id de equipo no encontrado: " + idEquipo);
        }
        this.equipoServicio.eliminarEquipoPorId(equipo.getIdEquipo());
        Map<String, Boolean> mensaje = new HashMap<>();
        mensaje.put("Equipo eliminado", Boolean.TRUE);
        return ResponseEntity.ok(mensaje);
    }
}
