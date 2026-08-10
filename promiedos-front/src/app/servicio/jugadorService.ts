import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Jugador } from '../modelo/jugador';

@Service()
export class JugadorService {
    private apiUrl = 'http://localhost:8080/api/jugadores';
    private http = inject(HttpClient);

    listarJugadores(){
        return this.http.get<Jugador[]>(this.apiUrl);
    }

    listarPorEquipo(idEquipo : number){
        return this.http.get<Jugador[]>(`${this.apiUrl}/equipo/${idEquipo}`);
    }

    obtenerJugador(id : number){
        return this.http.get<Jugador>(`${this.apiUrl}/${id}`);
    }

    guardarJugador(jugador : Jugador){
        return this.http.post<Jugador>(this.apiUrl, jugador);
    }

    actualizarJugador(id: number, jugador : Jugador){
        return this.http.put<Jugador>(`${this.apiUrl}/${id}`, jugador);
    }

    eliminarJugador(id : number){
        return this.http.delete<Jugador>(`${this.apiUrl}/${id}`);
    }
}
