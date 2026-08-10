import { Routes } from '@angular/router';
import { EquipoLista } from './componentes/equipo-lista/equipo-lista';
import { EquipoForm } from './componentes/equipo-form/equipo-form';
import { JugadorLista } from './componentes/jugador-lista/jugador-lista';
import { JugadorForm } from './componentes/jugador-form/jugador-form';
import { PartidoLista } from './componentes/partido-lista/partido-lista';
import { PartidoForm } from './componentes/partido-form/partido-form';
import { TablaPosicionesComponente } from './componentes/tabla-posiciones/tabla-posiciones';

export const routes: Routes = [
    {path: 'equipos', component: EquipoLista},
    {path:'equipos/nuevo', component:EquipoForm},
    {path:'equipos/editar/:id', component:EquipoForm},
    {path:'jugadores', component:JugadorLista},
    {path:'jugadores/nuevo', component:JugadorForm},
    {path:'jugadores/editar/:id', component:JugadorForm},
    {path:'partidos', component:PartidoLista},
    {path:'partidos/nuevo', component:PartidoForm},
    {path:'partidos/editar/:id', component:PartidoForm},
    {path:'tabla-posiciones', component:TablaPosicionesComponente},
    {path:'', redirectTo:'/equipos', pathMatch: 'full'}
];
