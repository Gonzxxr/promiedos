import { Jugador } from "./jugador";
import { Partido } from "./partido";

export interface Gol {
    idGol: number;
    jugador: Jugador;
    partido: Partido;
    tipoGol: string;
}
