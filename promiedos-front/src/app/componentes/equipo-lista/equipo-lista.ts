import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { Equipo } from '../../modelo/equipo';
import { EquipoService } from '../../servicio/equipoService';
import { Router } from '@angular/router';

@Component({
  selector: 'app-equipo-lista',
  imports: [CommonModule],
  templateUrl: './equipo-lista.html',
  styleUrl: './equipo-lista.css',
})
export class EquipoLista {
  equipos!: Equipo[];
  
  private equipoServicio = inject(EquipoService);
  private cdr = inject(ChangeDetectorRef);
  protected router = inject(Router);

  ngOnInit(){
    this.cargarEquipos();
  }

  cargarEquipos(){
    this.equipoServicio.listarEquipos().subscribe({
      next: (datos) => {
        this.equipos = datos;
        this.cdr.detectChanges();
      },
      error: (error) => console.log("Error al cargar equipos: ", error)
    })
  }

  eliminarEquipos(id: number){
    this.equipoServicio.eliminarEquipo(id).subscribe({
      next: () => this.cargarEquipos(),
      error: (errores) => console.log("Error al eliminar equipo: ", errores)
    })
  }
}
