import { ChangeDetectorRef, Component, inject } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Equipo } from '../../modelo/equipo';
import { EquipoService } from '../../servicio/equipoService';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-equipo-form',
  imports: [FormsModule],
  templateUrl: './equipo-form.html',
  styleUrl: './equipo-form.css',
})
export class EquipoForm {

  equipo: Equipo = {idEquipo: null!, nombreEquipo: '', ciudadEquipo: ''}
  id: number = 0;

  private equipoServicio = inject(EquipoService);
  private ruta = inject(ActivatedRoute);
  protected router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  ngOnInit(){
    this.id = this.ruta.snapshot.params['id'];
    if(this.id){
      this.equipoServicio.obtenerEquiposPorId(this.id).subscribe({
        next: (datos) =>{
          this.equipo = datos;
          this.cdr.detectChanges();
        },
        error: (error) => console.log("Error al encontrar el equipo: ", error)
      });
    }
  }

  onSubmit(){
    if(this.id){
      this.equipoServicio.actualizarEquipo(this.id,this.equipo).subscribe({
        next: () => this.router.navigate(['/equipos']),
        error: (error) => console.log("Error al actualizar equipo: ", error)
      });
    }
    else{
      this.equipoServicio.guardarEquipo(this.equipo).subscribe({
        next: () => this.router.navigate(['/equipos']),
        error: (error) => console.log("Error al agregar equipod: ", error)
      });
    }
  }



}
