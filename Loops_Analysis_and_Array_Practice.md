# Loop Evaluation Analysis & Array Practice Questions

## 1. Loop Evaluation Analysis (7 Problems)

Source: `Loop-Evaluation Questions.pdf`

### Weightage by Category
| Category | Problems | Count | Weightage |
| :--- | :--- | :---: | :---: |
| **Pattern Printing (Nested `for` loops)** | Palindromic Number Diamond, Factorial Sum Triangle, Hourglass Star Pattern, Butterfly Number Pattern | 4 | **57%** |
| **Number Theory & Digit Manipulation (`while` / `for`)** | Disarium Number, Happy Number, Smith Number Detector | 3 | **43%** |

### Key Patterns Tested
1. **Symmetric Two-Half Patterns (3/7):** Upper half + lower half with mirrored spaces and values (Diamond, Hourglass, Butterfly).
2. **Row-Wise Cumulative Math (1/7):** Computing values incrementally across rows (Factorial Sum Triangle).
3. **Digit Extraction & Repeated Reduction (2/7):** Using `% 10` and `/ 10` with position tracking (Disarium) or cycle detection (Happy Number).
4. **Prime Factorization + Digit Sum (1/7):** Combining a prime-factor loop with digit-sum logic and a composite check (Smith Number).

---

## 2. Array Practice Questions (1D & 2D Row-Based)

Matches the `Scanner` + `for`-loop style in `Array_Practice_Questions.md`.

### Part A: 1D Array Practice

#### 1. Second Largest Element
Read `n` and `n` integers. Print the second largest distinct element (or `-1` if none exists).
- **Input:** `5` then `10 20 20 5 8`
- **Output:** `10`

#### 2. Reverse Array In-Place
Read `n` and `n` integers. Reverse the array using two pointers (`left`, `right`) without creating a second array, then print it.
- **Input:** `5` then `1 2 3 4 5`
- **Output:** `5 4 3 2 1`

#### 3. Move All Zeros to End
Read `n` and `n` integers. Move all `0`s to the end while keeping the relative order of non-zero elements.
- **Input:** `6` then `0 1 0 3 12 0`
- **Output:** `1 3 12 0 0 0`

#### 4. Left Rotate by `k` Positions
Read `n`, `n` integers, and `k`. Rotate the array left by `k` steps and print it.
- **Input:** `5` then `1 2 3 4 5` then `2`
- **Output:** `3 4 5 1 2`

#### 5. Frequency of Each Element
Read `n` and `n` integers. Print each unique element and how many times it appears.
- **Input:** `6` then `1 2 2 3 1 4`
- **Output:**
```text
1: 2
2: 2
3: 1
4: 1
```

---

### Part B: 2D Array (Row-Wise) Practice

#### 6. Row-Wise Sum
Read `r`, `c`, and an `r x c` matrix. Print the sum of each row on a new line.
- **Input:** `2 3` then `1 2 3` / `4 5 6`
- **Output:**
```text
6
15
```

#### 7. Row with Maximum Sum
Read `r`, `c`, and an `r x c` matrix. Print the 1-based row number that has the largest sum.
- **Input:** `3 3` then `1 2 3` / `9 1 2` / `4 5 0`
- **Output:** `Row 2`

#### 8. Maximum Element in Each Row
Read `r`, `c`, and an `r x c` matrix. Print the largest element of each row.
- **Input:** `2 3` then `3 7 2` / `9 1 5`
- **Output:**
```text
7
9
```

#### 9. Reverse Each Row
Read `r`, `c`, and an `r x c` matrix. Reverse the elements within each row and print the updated matrix.
- **Input:** `2 3` then `1 2 3` / `4 5 6`
- **Output:**
```text
3 2 1
6 5 4
```

#### 10. Check Row-Wise Sorted
Read `r`, `c`, and an `r x c` matrix. For each row, print `"Sorted"` if it is in non-decreasing order, else `"Not Sorted"`.
- **Input:** `2 3` then `1 2 3` / `5 2 4`
- **Output:**
```text
Sorted
Not Sorted
```
