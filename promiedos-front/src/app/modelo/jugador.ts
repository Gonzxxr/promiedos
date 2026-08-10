import { Equipo } from "./equipo";

export interface Jugador {
    idJugador: number;
    nombreJugador: string;
    apellidoJugador: string;
    posicion: string;
    dorsal: number;
    equipo: Equipo;
}
