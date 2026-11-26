import { HttpErrorResponse } from '@angular/common/http';
import { DecimalPipe } from '@angular/common';
import { Component, OnInit, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CartStore } from '../cart/cart.store';
import { Product } from './product.model';
import { ProductService } from './product.service';

/**
 * COMPONENT: the class holds the page's state and behaviour; the .html file is the view.
 *
 * Standalone component: it lists what it needs in `imports` (no NgModule). In Angular 14
 * you would declare it in a module's `declarations`.
 *
 * State lives in SIGNALS. A signal is a value you read by calling it: products().
 * When a signal changes, the parts of the template that read it update.
 */
@Component({
  selector: 'app-products-page',
  imports: [ReactiveFormsModule, DecimalPipe],
  templateUrl: './products-page.html',
  styleUrl: './products-page.css',
})
export class ProductsPage implements OnInit {
  private readonly productService = inject(ProductService);
  private readonly cart = inject(CartStore);

  // --- state (signals) ---
  readonly products = signal<Product[]>([]);
  readonly loading = signal(false);
  readonly saving = signal(false);
  readonly errorMessage = signal<string | null>(null);

  // --- reactive form: validation rules mirror the API's @Valid rules ---
  // (Angular form = friendly check, API DTO = contract, SQL constraint = last defence)
  readonly form = new FormGroup({
    name: new FormControl('', {
      nonNullable: true,
      validators: [Validators.required, Validators.maxLength(100)],
    }),
    interestRate: new FormControl<number | null>(null, {
      validators: [Validators.required, Validators.min(0), Validators.max(99.99)],
    }),
  });

  // Lifecycle hook: Angular calls this once after the component is created.
  ngOnInit(): void {
    this.load();
  }

  load(): void {
    this.loading.set(true);
    this.errorMessage.set(null);

    // subscribe() is what actually sends the GET request.
    // HttpClient observables emit once and complete, so no manual unsubscribe is needed.
    this.productService.list().subscribe({
      next: (items) => {
        this.products.set(items);
        this.loading.set(false);
      },
      error: (err: HttpErrorResponse) => {
        this.errorMessage.set(this.describe(err));
        this.loading.set(false);
      },
    });
  }

  submit(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched(); // show every error message
      return;
    }

    const value = this.form.getRawValue();
    this.saving.set(true);
    this.errorMessage.set(null);

    this.productService
      .create({ name: value.name.trim(), interestRate: value.interestRate as number })
      .subscribe({
        next: () => {
          this.saving.set(false);
          this.form.reset({ name: '', interestRate: null });
          this.load(); // refresh the list from the server
        },
        error: (err: HttpErrorResponse) => {
          this.errorMessage.set(this.describe(err));
          this.saving.set(false);
        },
      });
  }

  addToCart(product: Product): void {
    this.cart.add(product);
  }

  delete(product: Product): void {
    this.cart.delete(product);
  }

  clear(): void {
    this.cart.items.set([]);
  }



  // Turn an HTTP status into a human message. These are the codes the Spring API returns.
  private describe(err: HttpErrorResponse): string {
    switch (err.status) {
      case 0:
        return 'Cannot reach the API. Is the Spring Boot app running on port 8080?';
      case 400:
        return 'The server rejected the input (400). Check the values.';
      case 409:
        return 'A product with that name already exists (409).';
      default:
        return `Unexpected error (${err.status}).`;
    }
  }
}
