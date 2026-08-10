package gm.Promiedos.repositorio;

import gm.Promiedos.modelo.Gol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GolRepositorio extends JpaRepository<Gol, Integer> {
    List<Gol> findByJugador_idJugador(Integer idJugador);
    List<Gol> findByPartido_idPartido(Integer idPartido);
}
