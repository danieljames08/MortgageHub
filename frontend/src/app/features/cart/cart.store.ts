import { Injectable } from '@angular/core';
import { signal } from '@angular/core';
import { Product } from '../products/product.model';
import { computed } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class CartStore {
  readonly items = signal<Product[]>([]);
  readonly count = computed(() => this.items().length)
  readonly names = computed(() => this.items().map(p => p.name).join(", "));
  readonly itemIds = computed(() => new Set(this.items().map(p => p.id)));
  add(product: Product){
    this.items.update(list => list.includes(product) ? list : [...list, product]);
  }

  delete(product: Product){
    this.items.update(list => list.filter(p => p.id !== product.id))
  }

  has(id: string): boolean{
    return this.items().some(p => p.id === id);
  }

}
