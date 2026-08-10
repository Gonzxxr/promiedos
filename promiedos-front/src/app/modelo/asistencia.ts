import { Jugador } from "./jugador";
import { Partido } from "./partido";

export interface Asistencia {
    idAsistencia: number;
    jugador: Jugador;
    partido: Partido;
}
