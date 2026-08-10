import { Equipo } from "./equipo";

export interface Partido {
    idPartido: number;
    equipoLocal: Equipo;
    equipoVisitante: Equipo;
    golesLocal: number;
    golesVisitante: number;
    fecha: string;
    estadoPartido: string;
}
