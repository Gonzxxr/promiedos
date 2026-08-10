import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { PartidoService } from '../../servicio/partidoService';
import { Router } from '@angular/router';
import { Partido } from '../../modelo/partido';

@Component({
  selector: 'app-partido-lista',
  imports: [],
  templateUrl: './partido-lista.html',
  styleUrl: './partido-lista.css',
})
export class PartidoLista {
  partidos !: Partido[];
  private partidoServicio = inject(PartidoService);
  private cdr = inject(ChangeDetectorRef);
  protected router = inject(Router);

  ngOnInit(){
    this.cargarPartidos();
  }

  cargarPartidos(){
    this.partidoServicio.listarPartidos().subscribe({
      next: (datos) => {
        this.partidos = datos;
        this.cdr.detectChanges();
      },
      error: (error) => console.log("Error al listar Partidos: ", error)
    })
  }

  eliminarPartidos(idPartido: number){
    this.partidoServicio.eliminarPartido(idPartido).subscribe({
      next: () => this.cargarPartidos(),
      error: (error) => console.log("Error al eliminar partido: ", error)
    })
  }
}
