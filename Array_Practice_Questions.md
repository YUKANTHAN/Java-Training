# Array Practice Questions — Beginner Level

Matches the existing style in `Array Problems/Day 6`, `Day 7`, `Day 8`:
- `import java.util.Scanner;`
- `Scanner sc = new Scanner(System.in);`
- Read size `n`, then `int arr[] = new int[n];`
- Fill with `for(int i=0;i<n;i++) arr[i] = sc.nextInt();`
- Process with simple `for` loops
- Print with `System.out.println()`

---

## Day 6 — 1D Arrays (Basic)

### 1. Print Array Elements
Read size `n` and `n` integers. Print all elements separated by space.

**Input:** `5` then `10 20 30 40 50`
**Output:** `10 20 30 40 50`

### 2. Sum of All Elements
Read array, print the total sum.

**Input:** `4` then `1 2 3 4`
**Output:** `10`

### 3. Find Largest Number
Read array, print the largest element.

**Input:** `5` then `3 7 2 9 1`
**Output:** `Largest number: 9`

### 4. Find Smallest Number
Read array, print the smallest element.

**Input:** `5` then `3 7 2 9 1`
**Output:** `Smallest number: 1`

### 5. Sum of Even and Odd Elements Separately
Read array, print sum of even elements and sum of odd elements.

**Input:** `6` then `1 2 3 4 5 6`
**Output:**
```
Sum of even: 12
Sum of odd: 9
```

### 6. Count Positive, Negative, Zero
Read array, print count of positive, negative, and zero elements.

**Input:** `6` then `-1 0 2 0 -3 4`
**Output:**
```
Positive 2
Negative 2
Zero 2
```

### 7. Search an Element (Linear Search)
Read array and a key `k`. Print index where found (1-based), or "Element not found".

**Input:** `5` then `10 20 30 40 50` then `30`
**Output:** `Element found at index 3`

### 8. Check if Two Arrays Are Equal
Read two arrays of same size. Print "Arrays are Equal" if all elements match, else "Arrays are not equal".

**Input:** `3` then `1 2 3` then `1 2 3`
**Output:** `Arrays are Equal`

### 9. Separate Even then Odd
Read array. Print all even elements first, then all odd elements.

**Input:** `6` then `1 2 3 4 5 6`
**Output:** `2 4 6 1 3 5`

### 10. Average of Array
Read array, print integer average (sum / n).

**Input:** `5` then `10 20 30 40 50`
**Output:** `30`

---

## Day 7 — 2D Arrays (Basic)

### 11. Read and Print 2D Matrix
Read `n` and `m`, then `n x m` matrix. Print it row by row.

**Input:** `2 3` then `1 2 3 4 5 6`
**Output:**
```
1 2 3
4 5 6
```

### 12. Find Largest Element in 2D Matrix
Read square matrix `n x n`, print the maximum value.

**Input:** `2` then `1 5 3 9`
**Output:** `Max: 9`

### 13. Sum of Diagonal Elements
Read square matrix `n x n`, print sum of main diagonal (where i == j).

**Input:** `3` then `1 2 3 4 5 6 7 8 9`
**Output:** `Sum of Diagonal Elements: 15`

### 14. Transpose of Square Matrix
Read square matrix `n x n`, print its transpose (rows become columns).

**Input:** `2` then `1 2 3 4`
**Output:**
```
1 3
2 4
```

### 15. Addition of Two Matrices
Read two `n x n` matrices, print their sum.

**Input:** `2` then `1 2 3 4` then `5 6 7 8`
**Output:**
```
6 8
10 12
```

### 16. Search in 2D Matrix
Read `n x m` matrix and key `k`. Print row and column (1-based) where found.

**Input:** `2 2` then `1 2 3 4` then `3`
**Output:**
```
Row: 2
Column: 1
```

### 17. Sum of Each Row
Read `n x m` matrix, print sum of each row on separate lines.

**Input:** `2 3` then `1 2 3 4 5 6`
**Output:**
```
6
15
```

### 18. Row with Maximum Sum
Read `n x m` matrix, print the row number (1-based) with the maximum sum and the sum value.

**Input:** `2 3` then `1 2 3 4 5 6`
**Output:**
```
2
15
```

### 19. Boundary Elements of 2D Matrix
Read `n x m` matrix. Print boundary elements (first row, last row, first column, last column), print spaces for inner elements.

**Input:** `3 3` then `1 2 3 4 5 6 7 8 9`
**Output:**
```
1 2 3
4   6
7 8 9
```

### 20. Identity Matrix Check
Read `n x m` matrix. Check if all diagonal elements are 1. Print "Identity Matrix" or "Not an Identity Matrix".

**Input:** `3 3` then `1 0 0 0 1 0 0 0 1`
**Output:** `Identity Matrix`

### 21. Maximum Product of Two Elements
Read 1D array of size `n`. Find maximum product of any two distinct elements.

**Input:** `4` then `1 2 3 4`
**Output:** `12`

### 22. Mirror Array
Read 1D array, print it forward then backward (mirror).

**Input:** `4` then `1 2 3 4`
**Output:** `1 2 3 4 4 3 2 1`

---

## Day 8 — 2D Matrix Operations

### 23. Interchange First and Last Rows
Read `n x m` matrix, swap the first row with the last row, print result.

**Input:** `3 2` then `1 2 3 4 5 6`
**Output:**
```
5 6
3 4
1 2
```

### 24. Rotate Matrix 90 Degrees
Read `n x m` matrix, transpose it and print (simplified 90-degree rotation step).

**Input:** `2 3` then `1 2 3 4 5 6`
**Output:** (transposed)
```
1 4
2 5
3 6
```

### 25. Interchange Primary and Secondary Diagonal Elements
Read square matrix `n x n`. Swap elements on primary diagonal (i==j) with secondary diagonal (i+j==n-1), print result.

**Input:** `3` then `1 2 3 4 5 6 7 8 9`
**Output:**
```
3 2 1
4 5 6
9 8 7
```

---

## Solution Template (copy this for each question)

```java
import java.util.Scanner;

public class QuestionName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // your logic here using simple for loops
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
```

For 2D questions:

```java
import java.util.Scanner;

public class QuestionName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int arr[][] = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        // your logic here using nested for loops
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
```

---

## Suggested Order

1. **Day 6: Questions 1–5** — get comfortable with 1D array input and single loop
2. **Day 6: Questions 6–10** — counting, search, comparison, average
3. **Day 7: Questions 11–15** — 2D input, diagonal, transpose, addition
4. **Day 7: Questions 16–22** — 2D search, row sums, boundary, mirror, max product
5. **Day 8: Questions 23–25** — row swap, rotation, diagonal interchange

Create each as its own `.java` file in the matching `Array Problems/Day X` folder.
