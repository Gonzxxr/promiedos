import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Asistencia } from '../modelo/asistencia';

@Service()
export class AsistenciaService {
    private apiUrl = 'http://localhost:8080/api/asistencias';
    private http = inject(HttpClient);

    listarPorPartido(idPartido : number){
            return this.http.get<Asistencia[]>(`${this.apiUrl}/partidos/${idPartido}`);
        }
    
        listarPorJugador(idJugador : number){
            return this.http.get<Asistencia[]>(`${this.apiUrl}/jugadores/${idJugador}`);
        }
    
        buscarGol(id : number){
            return this.http.get<Asistencia>(`${this.apiUrl}/${id}`);
        }
    
        agregarGol(asistencia: Asistencia){
            return this.http.post<Asistencia>(this.apiUrl, asistencia);
        }
    
        eliminarGol(id : number){
            return this.http.delete<Asistencia>(`${this.apiUrl}/${id}`);
        }
}
