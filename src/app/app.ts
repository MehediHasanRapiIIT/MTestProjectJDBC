import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { GetDetails } from './components/get-details/get-details';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('TestProject');
}
