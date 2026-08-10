package gm.Promiedos.scheduler;

import gm.Promiedos.modelo.EstadoPartido;
import gm.Promiedos.modelo.Partido;
import gm.Promiedos.repositorio.PartidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class PartidoScheduler {
    @Autowired
    private PartidoRepositorio partidoRepositorio;

    @Scheduled(cron = "0 0 * * * *")
    public void actualizarEstadoPartidos() {
        List<Partido> partidos = partidoRepositorio.findByEstadoAndFecha(EstadoPartido.PENDIENTE, LocalDate.now());
            for(Partido p: partidos){
                p.setEstadoPartido(EstadoPartido.JUGADO);
            }
            partidoRepositorio.saveAll(partidos);
    }
}