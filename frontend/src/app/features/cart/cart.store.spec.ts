import { beforeEach, describe, expect, it } from 'vitest';

import { Product } from '../products/product.model';
import { CartStore } from './cart.store';

// a small helper that builds a fake product
const loan = (id: string, name = 'Loan'): Product => ({
  id, name, interestRate: 8.5, active: true,
});

describe('CartStore', () => {
  let store: CartStore;

  beforeEach(() => {
    store = new CartStore();     // a fresh, empty store before EVERY test
  });

  it('starts empty', () => {
    expect(store.count()).toBe(0);
  });

  // write the rest yourself (below)
});
