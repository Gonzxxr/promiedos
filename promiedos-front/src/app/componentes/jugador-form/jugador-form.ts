import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { Jugador } from '../../modelo/jugador';
import { JugadorService } from '../../servicio/jugadorService';
import { ActivatedRoute, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { Equipo } from '../../modelo/equipo';
import { EquipoService } from '../../servicio/equipoService';

@Component({
  selector: 'app-jugador-form',
  imports: [FormsModule],
  templateUrl: './jugador-form.html',
  styleUrl: './jugador-form.css',
})
export class JugadorForm {
  jugador: Jugador = {
    idJugador: null!, nombreJugador: "", apellidoJugador: "", dorsal: null!, equipo: null!,
    posicion: ''
  }
  equipos!: Equipo[];
  id : number = 0;
  private jugadorServicio = inject(JugadorService);
  private equipoServicio = inject(EquipoService);
  private ruta = inject(ActivatedRoute);
  protected router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(){
    this.cargarEquipos();
    this.id = this.ruta.snapshot.params['id'];

    this.jugadorServicio.obtenerJugador(this.id).subscribe({
      next: (datos) =>{
        this.jugador = datos;
        this.cdr.detectChanges();
      },
      error: (error) => console.log("Error al encontrar jugador: ", error)
    })
  }

  cargarEquipos(){
    this.equipoServicio.listarEquipos().subscribe({
      next: (datos) => {
        this.equipos = datos;
        this.cdr.detectChanges();
      },
      error: (error) => console.log("Error al listar equipos: ", error)
    })
  }

  onSubmit(){
    if(this.id){
      this.jugadorServicio.actualizarJugador(this.id, this.jugador).subscribe({
        next: () => this.router.navigate(['/jugadores']),
        error: (error) => console.log("Error a actualizar jugador: ", error)
      })
    }
    else{
      this.jugadorServicio.guardarJugador(this.jugador).subscribe({
        next: () => this.router.navigate(['/jugadores']),
        error: (error) => console.log("Error al guardar jugador: ", error)
      })
    }
  }
}
