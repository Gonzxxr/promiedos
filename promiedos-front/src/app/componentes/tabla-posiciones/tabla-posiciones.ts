import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { PartidoService } from '../../servicio/partidoService';
import { TablaPosiciones } from '../../modelo/tablaPosiciones';

@Component({
  selector: 'app-tabla-posiciones',
  imports: [],
  templateUrl: './tabla-posiciones.html',
  styleUrl: './tabla-posiciones.css',
})
export class TablaPosicionesComponente {
  posiciones: TablaPosiciones[] = [];
  cargando = true;

  private partidoServicio = inject(PartidoService);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit() {
    this.cargarTabla();
  }

  cargarTabla() {
    this.cargando = true;
    this.partidoServicio.obtenerTablaPosiciones().subscribe({
      next: (datos) => {
        this.posiciones = datos;
        this.cargando = false;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.log('Error al cargar tabla de posiciones:', error);
        this.cargando = false;
        this.cdr.detectChanges();
      }
    });
  }
}
