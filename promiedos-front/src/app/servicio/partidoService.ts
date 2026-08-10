import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Partido } from '../modelo/partido';
import { TablaPosiciones } from '../modelo/tablaPosiciones';

@Injectable({
    providedIn: 'root'
})
export class PartidoService {
    private apiUrl = 'http://localhost:8080/api/partidos';
    private http = inject(HttpClient);

    listarPartidos(){
        return this.http.get<Partido[]>(this.apiUrl);
    }

    obtenerPartidos(id : number){
        return this.http.get<Partido>(`${this.apiUrl}/${id}`);
    }

    actualizarResultado(id: number, resultado: {golesLocal: number, golesVisitante: number}){
        return this.http.put<Partido>(`${this.apiUrl}/${id}/resultado`, resultado);
    }

    obtenerTablaPosiciones(){
        return this.http.get<TablaPosiciones[]>(`${this.apiUrl}/tabla-posiciones`);
    }

    actualizarPartido(id: number, partido: Partido){
        return this.http.put<Partido>(`${this.apiUrl}/${id}`, partido);
    }
    agregarPartido(partido : Partido){
        return this.http.post<Partido>(this.apiUrl, partido);
    }

    eliminarPartido(id: number){
        return this.http.delete<Partido>(`${this.apiUrl}/${id}`);
    }
}
