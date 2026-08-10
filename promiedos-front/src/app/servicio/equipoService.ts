import { HttpClient } from '@angular/common/http';
import {inject, Injectable} from '@angular/core';
import { Equipo } from '../modelo/equipo';


@Injectable({
    providedIn:'root'
})
export class EquipoService {
    private apiUrl = 'http://localhost:8080/api/equipos';
    private http = inject(HttpClient);

    listarEquipos(){
        return this.http.get<Equipo[]>(this.apiUrl);
    }

    obtenerEquiposPorId(id: number){
        return this.http.get<Equipo>(`${this.apiUrl}/${id}`);
    }

    guardarEquipo(equipo : Equipo){
        return this.http.post<Equipo>(this.apiUrl, equipo);
    }

    actualizarEquipo(id: number, equipo: Equipo){
        return this.http.put<Equipo>(`${this.apiUrl}/${id}`, equipo);
    }

    eliminarEquipo(id : number){
        return this.http.delete<Equipo>(`${this.apiUrl}/${id}`);
    }
}
