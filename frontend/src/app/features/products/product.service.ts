import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

import { NewProduct, Product } from './product.model';

/**
 * SERVICE: the only place that knows HOW to talk to the API. Components ask the service
 * for data and never build URLs themselves.
 *
 * @Injectable({ providedIn: 'root' }) = Angular creates ONE shared instance for the whole
 * app (a singleton), like a Spring @Service bean.
 *
 * inject(HttpClient) is the modern way to get a dependency. In Angular 14 code you will
 * see the older constructor style: constructor(private http: HttpClient) {}
 * Both do the same thing; inject() also works outside constructors.
 *
 * HttpClient methods return an Observable. NOTHING is sent until someone subscribes.
 */
@Injectable({ providedIn: 'root' })
export class ProductService {
  private readonly http = inject(HttpClient);

  // The Spring Boot API from Layer 1. CORS on the backend allows http://localhost:4200.
  private readonly baseUrl = 'http://localhost:8080/api/products';

  // GET /api/products
  list(): Observable<Product[]> {
    return this.http.get<Product[]>(this.baseUrl);
  }

  // POST /api/products with a JSON body; HttpClient sets Content-Type: application/json
  create(product: NewProduct): Observable<Product> {
    return this.http.post<Product>(this.baseUrl, product);
  }
}
