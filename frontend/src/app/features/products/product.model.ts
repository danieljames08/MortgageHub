// MODEL: TypeScript shapes that mirror the JSON our Spring API sends and receives.
// They exist only at compile time (types are erased in the browser).
//
// Compare with the backend:
//   Product         <->  ProductResponse   (what the API sends out)
//   NewProduct      <->  CreateProductRequest (what the API accepts)
// If the Java DTO changes, these must change too: this is the API contract.

export interface Product {
  id: string;            // Java UUID arrives as a string
  name: string;
  interestRate: number;  // Java BigDecimal arrives as a JSON number (8.40 becomes 8.4)
  active: boolean;
}

export interface NewProduct {
  name: string;
  interestRate: number;
}
