import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { EquipoLista } from './componentes/equipo-lista/equipo-lista';
import { Navbar } from './componentes/navbar/navbar';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Navbar],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('promiedos-front');
}
