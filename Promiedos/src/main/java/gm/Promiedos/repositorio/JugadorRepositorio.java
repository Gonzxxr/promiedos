package gm.Promiedos.repositorio;

import gm.Promiedos.modelo.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JugadorRepositorio extends JpaRepository<Jugador, Integer> {
    List<Jugador> findByEquipo_IdEquipo(Integer idEquipo);
}
