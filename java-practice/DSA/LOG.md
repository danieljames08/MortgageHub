# DSA Log

Each problem is solved in Java and JS, then compared. Times are for both languages together.

| Day | Problem | Pattern | Big-O (time / space) | Java | JS | Time | Notes |
|---|---|---|---|---|---|---|---|
| 6 | Sum of 1 to n | loop, math formula, recursion | loop O(n) / O(1); formula O(1) / O(1); recursion O(n) / O(n) | done | done | -- | Recursion crashes at large n: Java StackOverflowError, JS "Maximum call stack size exceeded". int overflows at n = 100000, so use long. |
| 6 | Count Even and Odd | single pass with % | O(n) / O(1) | done | done | -- | JS `for...in` loops over indexes, `for...of` over values. Java ternary can't be a statement. Print arrays with Arrays.toString. Check `% 2 == 0`, because -3 % 2 is -1. |
| 7 | FizzBuzz | if/else order, most specific first | O(n) / O(n) | done | done | -- | Check 15 before 3 and 5. A JS array can mix numbers and strings; Java forced String.valueOf. Use an array when the size is known, a List otherwise. |
| 7 | Factorial | running product starting at 1 | O(n) / O(1) | done | done | -- | A product starts at 1, not 0. int is safe to 12!, long to 20!, then silent overflow. BigInteger is immutable (fact = fact.multiply). JS Number loses precision above 2^53; use BigInt. |
| 7 | Is Prime | trial division up to the square root | O(sqrt n) / O(1) | done | done | -- | Divisors come in pairs, so stop at i * i <= n. Use a long i to avoid overflow. The guard n < 2 handles negatives. A boolean method must match its name. 1,000,000,007 takes about 31,623 steps instead of about 1e9. |
| 7 | Reverse a Number | digit extraction (% 10, / 10) | O(d) / O(1), d = number of digits | done | done | -- | Java % keeps the sign, so negatives work without extra code. Trailing zeros drop out on their own. JS needs Math.trunc (not floor). Build rev as a long and return 0 on overflow. |
| 7 | Sum of 1 to n (timed redo) | math formula n(n+1)/2 | O(1) / O(1) | done | done | 7:40 | int * int overflowed before widening to long. Cast first: (long) n * (n + 1) / 2. |
| 8 | Find Max and Min | single pass, start from first element | O(n) / O(1) | done | skipped | -- | max = 0 fails on all-negative arrays; guard before arr[0]; throw in method, catch in caller |
| 8 | Sum and Average | single pass; reuse sum() | O(n) / O(1) | done | done | -- | (double) cast before dividing; guard the divisor, not the sum; use unchecked exceptions for bad input |
| 8 | Reverse Array in place | two pointers | O(n) / O(1) | done | __ | -- | use left < right, never != (even lengths cross); void works because the reference is shared |

## Patterns learned so far
- **Running total and running product**: start a sum at 0 and a product at 1.
- **Guard clause**: reject bad input first, then write the main logic without nesting.
- **Order of conditions**: check the most specific case first (FizzBuzz).
- **Square-root bound**: you only need to check divisors up to the square root.
- **Digit extraction**: % 10 takes the last digit, / 10 drops it.

## Java vs JS traps
- Java int and long overflow silently. JS numbers lose precision above 2^53 (Number.MAX_SAFE_INTEGER).
- Java integer division truncates. JS `/` gives decimals, so use Math.trunc.
- Java ternaries must produce a value. JS allows them as statements, but don't use them that way.
- Printing an array: Java needs Arrays.toString, while JS console.log shows the contents.
- JS `for...in` gives keys and `for...of` gives values. Java uses `for (int x : arr)`.