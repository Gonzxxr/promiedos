package gm.Promiedos.servicio;

import gm.Promiedos.DTO.TablaPosicionesDTO;
import gm.Promiedos.excepcion.RecursoNoEncontradoExcepcion;
import gm.Promiedos.modelo.Equipo;
import gm.Promiedos.modelo.EstadoPartido;
import gm.Promiedos.modelo.Partido;
import gm.Promiedos.repositorio.EquipoRepositorio;
import gm.Promiedos.repositorio.PartidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PartidoServicio implements IPartidoServicio{
    @Autowired
    private PartidoRepositorio partidoRepositorio;
    @Autowired
    private EquipoRepositorio equipoRepositorio;

    @Override
    public List<Partido> listarPartidos() {

        return this.partidoRepositorio.findAll();
    }

    @Override
    public Partido obtenerPartidoPorId(Integer id) {
        Partido partido = this.partidoRepositorio.findById(id).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id del partido no encontrado: " + id));
        return partido;
    }

    @Override
    public void actualizarResultado(Integer idPartido, Integer golesLocal, Integer golesVisitante) {
        Partido partido = this.partidoRepositorio.findById(idPartido).orElseThrow(() -> new RecursoNoEncontradoExcepcion("Id de partido no encontrado: " + idPartido));
        partido.setGolesLocal(golesLocal);
        partido.setGolesVisitante(golesVisitante);
        partido.setEstadoPartido(EstadoPartido.JUGADO);
        partidoRepositorio.save(partido);
    }

    @Override
    public void agregarPartido(Partido partido) {
        this.partidoRepositorio.save(partido);
    }

    @Override
    public void eliminarPartidoPorId(Integer id) {
        this.partidoRepositorio.deleteById(id);
    }

    @Override
    public List<TablaPosicionesDTO> calcularTablaPosiciones() {
        List<Partido> partidos = this.partidoRepositorio.findAll();
        List<Equipo> equipos = this.equipoRepositorio.findAll();
        List<TablaPosicionesDTO> tablaPosicionesLista = new ArrayList<>();
        for (Equipo equipo: equipos){
            int contadorPartidosJugados = 0;
            int partidosEmpatados = 0;
            int partidosGanados = 0;
            int partidosPerdidos = 0;
            int diferenciaDeGoles = 0;
            int golesAFavor = 0;
            int golesEnContra = 0;
            for(Partido partido: partidos){
                if((partido.getEquipoLocal().getIdEquipo().equals(equipo.getIdEquipo()) || partido.getEquipoVisitante().getIdEquipo().equals(equipo.getIdEquipo())) && partido.getEstadoPartido().equals(EstadoPartido.JUGADO)) {
                    contadorPartidosJugados++;
                    if((partido.getGolesLocal() > partido.getGolesVisitante()) && partido.getEquipoLocal().getIdEquipo().equals(equipo.getIdEquipo())) {
                        partidosGanados++;
                    }else if((partido.getGolesLocal() < partido.getGolesVisitante()) && partido.getEquipoLocal().getIdEquipo().equals(equipo.getIdEquipo())){
                        partidosPerdidos++;
                    }else if((partido.getGolesLocal() < partido.getGolesVisitante()) && partido.getEquipoVisitante().getIdEquipo().equals(equipo.getIdEquipo())){
                        partidosGanados++;
                    }else if((partido.getGolesLocal() > partido.getGolesVisitante()) && partido.getEquipoVisitante().getIdEquipo().equals(equipo.getIdEquipo())){
                        partidosPerdidos++;
                    } else{
                        partidosEmpatados++;
                    }
                }
                if ((partido.getEquipoLocal().getIdEquipo().equals(equipo.getIdEquipo())) && partido.getEstadoPartido().equals(EstadoPartido.JUGADO)) {
                    golesAFavor += partido.getGolesLocal();
                    golesEnContra += partido.getGolesVisitante();
                }else if(partido.getEquipoVisitante().getIdEquipo().equals(equipo.getIdEquipo()) && partido.getEstadoPartido().equals(EstadoPartido.JUGADO)){
                    golesAFavor += partido.getGolesVisitante();
                    golesEnContra += partido.getGolesLocal();
                }
            }
            diferenciaDeGoles = golesAFavor - golesEnContra;
            TablaPosicionesDTO tablaPosiciones = new TablaPosicionesDTO();
            tablaPosiciones.setNombreEquipo(equipo.getNombreEquipo());
            tablaPosiciones.setPartidosJugados(contadorPartidosJugados);
            tablaPosiciones.setPartidosEmpatados(partidosEmpatados);
            tablaPosiciones.setPartidosGanados(partidosGanados);
            tablaPosiciones.setPartidosPerdidos(partidosPerdidos);
            tablaPosiciones.setDiferenciaDeGoles(diferenciaDeGoles);
            tablaPosiciones.setPuntos((partidosGanados * 3) + partidosEmpatados);
            tablaPosiciones.setGolesAFavor(golesAFavor);
            tablaPosiciones.setGolesEnContra(golesEnContra);
            tablaPosicionesLista.add(tablaPosiciones);
        }
        tablaPosicionesLista.sort((a, b) -> {
            if(a.getPuntos() != b.getPuntos()) {
                return b.getPuntos() - a.getPuntos();
            }if(b.getDiferenciaDeGoles() != a.getDiferenciaDeGoles()){
                return b.getDiferenciaDeGoles() - a.getDiferenciaDeGoles();
            }
            return b.getGolesAFavor() - a.getGolesAFavor();
        });
        return tablaPosicionesLista;
    }
}
