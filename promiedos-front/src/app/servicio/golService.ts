import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Gol } from '../modelo/gol';

@Service()
export class GolService {
    private apiUrl = 'http://localhost:8080/api/goles';
    private http = inject(HttpClient);

    listarPorPartido(idPartido : number){
        return this.http.get<Gol[]>(`${this.apiUrl}/partidos/${idPartido}`);
    }

    listarPorJugador(idJugador : number){
        return this.http.get<Gol[]>(`${this.apiUrl}/jugadores/${idJugador}`);
    }

    buscarGol(id : number){
        return this.http.get<Gol>(`${this.apiUrl}/${id}`);
    }

    agregarGol(gol: Gol){
        return this.http.post<Gol>(this.apiUrl, gol);
    }

    eliminarGol(id : number){
        return this.http.delete<Gol>(`${this.apiUrl}/${id}`);
    }
}
