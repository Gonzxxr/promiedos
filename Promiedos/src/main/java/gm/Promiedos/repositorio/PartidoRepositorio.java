package gm.Promiedos.repositorio;

import gm.Promiedos.DTO.TablaPosicionesDTO;
import gm.Promiedos.modelo.EstadoPartido;
import gm.Promiedos.modelo.Partido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PartidoRepositorio extends JpaRepository<Partido, Integer> {
    @Query("select p from Partido p where p.estadoPartido = :estado and p.fecha < :fecha")
    List<Partido> findByEstadoAndFecha(EstadoPartido estado, LocalDate fecha);
}
