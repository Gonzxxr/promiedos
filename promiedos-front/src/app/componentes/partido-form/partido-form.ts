import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { Partido } from '../../modelo/partido';
import { PartidoService } from '../../servicio/partidoService';
import { EquipoService } from '../../servicio/equipoService';
import { ActivatedRoute, Router } from '@angular/router';
import { Equipo } from '../../modelo/equipo';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-partido-form',
  imports: [FormsModule],
  templateUrl: './partido-form.html',
  styleUrl: './partido-form.css',
})
export class PartidoForm {
  partido: Partido = {
    idPartido: null!, equipoLocal: undefined!, equipoVisitante: undefined!, golesLocal: 0, golesVisitante: 0, fecha: '', estadoPartido: 'PENDIENTE'
  }

  private partidoServicio = inject(PartidoService);
  private equipoServicio = inject(EquipoService);
  protected router = inject(Router);
  private ruta = inject(ActivatedRoute);
  private cdr = inject(ChangeDetectorRef);

  equipos !: Equipo[];
  id: number = 0;

  compareWith = (equipo1: Equipo | null | undefined, equipo2: Equipo | null | undefined) => {
    return equipo1?.idEquipo === equipo2?.idEquipo;
  };

  ngOnInit(){
    this.id = Number(this.ruta.snapshot.params['id'] || 0);
    this.cargarEquipos();

    if(this.id){
      this.partidoServicio.obtenerPartidos(this.id).subscribe({
        next: (datos) =>{
          this.partido = datos;
          this.sincronizarEquiposSeleccionados();
          this.cdr.detectChanges();
        },
        error: (error) => console.log("Error al obtener partidos: ", error)
      });
    }
  }

  cargarEquipos(){
    this.equipoServicio.listarEquipos().subscribe({
      next: (datos) => {
        this.equipos = datos;
        this.sincronizarEquiposSeleccionados();
        this.cdr.detectChanges();
      },
      error : (error) => console.log("Error al listar equipos: ", error)
    })
  }

  private sincronizarEquiposSeleccionados(){
    if (!this.equipos?.length) {
      return;
    }

    this.partido.equipoLocal = this.equipos.find(equipo => equipo.idEquipo === this.partido.equipoLocal?.idEquipo) ?? this.partido.equipoLocal;
    this.partido.equipoVisitante = this.equipos.find(equipo => equipo.idEquipo === this.partido.equipoVisitante?.idEquipo) ?? this.partido.equipoVisitante;
  }

  onSubmit(){
    console.log(this.partido);

    if (!this.partido.estadoPartido) {
      this.partido.estadoPartido = 'PENDIENTE';
    }

    if(this.id){
      this.partidoServicio.actualizarPartido(this.id, this.partido).subscribe({
        next: () => this.router.navigate(['/partidos']),
        error: (error) => console.log("Error al actualizar partido: ", error)
      })
    }
    else{
      this.partidoServicio.agregarPartido(this.partido).subscribe({
        next: () => this.router.navigate(['/partidos']),
        error: (error) => console.log("Error al guardar partido: ", error)
      })
    }
  }
}
