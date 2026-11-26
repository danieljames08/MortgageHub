import { Component, signal, inject } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { CartStore } from './features/cart/cart.store';

@Component({
  imports: [RouterOutlet],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('frontend');
  protected readonly cart = inject(CartStore);
}
