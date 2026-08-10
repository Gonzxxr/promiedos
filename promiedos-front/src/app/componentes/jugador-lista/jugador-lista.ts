import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { Jugador } from '../../modelo/jugador';
import { JugadorService } from '../../servicio/jugadorService';
import { Router } from '@angular/router';

@Component({
  selector: 'app-jugador-lista',
  imports: [],
  templateUrl: './jugador-lista.html',
  styleUrl: './jugador-lista.css',
})
export class JugadorLista {
  jugadores !: Jugador[];
  private jugadorServicio = inject(JugadorService);
  private cdr = inject(ChangeDetectorRef);
  protected router = inject(Router);

  ngOnInit(){
    this.cargarJugadores();
  }

  cargarJugadores(){
    this.jugadorServicio.listarJugadores().subscribe({
      next: (datos) => {
        this.jugadores = datos;
        this.cdr.detectChanges();
      },
      error: (error) => console.log("Error al cargar jugadores: ", error)
    })
  }

  eliminarJugadores(idJugador: number){
    this.jugadorServicio.eliminarJugador(idJugador).subscribe({
      next: () => this.cargarJugadores(),
      error: (error) => console.log("Error al eliminar jugador: ", error)
    })
  }

  



}
