package gm.Promiedos.servicio;


import gm.Promiedos.DTO.TablaPosicionesDTO;
import gm.Promiedos.modelo.Partido;
import org.apache.tomcat.util.modeler.ParameterInfo;

import java.util.List;

public interface IPartidoServicio {
    List<Partido> listarPartidos();
    Partido obtenerPartidoPorId(Integer id);
    void actualizarResultado(Integer idPartido, Integer golesLocal, Integer golesVisitante);
    void agregarPartido(Partido partido);
    void eliminarPartidoPorId(Integer id);
    List<TablaPosicionesDTO> calcularTablaPosiciones();
}
