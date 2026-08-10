package gm.Promiedos.repositorio;

import gm.Promiedos.modelo.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AsistenciaRepositorio extends JpaRepository<Asistencia, Integer> {
    List<Asistencia> findByJugador_idJugador(Integer idJugador);
    List<Asistencia> findByPartido_idPartido(Integer idPartido);
}
