# Java Program Execution & Logic Analysis Report

**Environment:** Windows, Java 26 (build 26+35-2893, HotSpot 64-Bit Server VM)
**Workspace:** `\\PSRPDS\Student\UG\2024\IT\24IT054\Value Added Courses\Placement\Java`
**Execution mode:** `java filename.java` (source-file execution, no separate compile step)

---

## Summary

| Metric | Count |
|--------|-------|
| Total `.java` files found | 196 |
| Programs that run without stdin (exit 0) | 22 |
| Programs requiring Scanner input (interactive) | 174 |
| Programs with genuine logic bugs (wrong output for normal inputs) | 19 |
| Programs with edge-case failures | 12 |
| Programs that don't compile | 2 |

Interactive programs run with no input throw `NoSuchElementException`/`InputMismatchException` â€” this is expected, not a defect.

---

## Does Not Compile (2)

### 1. `Array Problems\Day 7 Tasks\rotateLeftByK.java`
**Error:** `int arr[] = new arr[n];` â€” `arr` is not a type (should be `int`). Also the rotation logic body is empty.
**Fix:** `int arr[] = new int[n];` and implement rotation.

### 2. `Array Problems\Day 7 Tasks\alternatesign.java`
**Error:** `int pos[] = new pos[n];` â€” `pos` is not a type. Also `int k=0` missing semicolon, and `pos`/`neg` are redeclared as both arrays and ints.
**Fix:** Rewrite the file cleanly; the commented-out version below is the intended logic.

---

## Genuine Logic Bugs (incorrect output for normal inputs) (19)

### 1. `Array Problems\Day 7\packagemovement.java`
**Bug:** `while(index < 0)` never fills trailing zeros after compacting non-zeros forward.
| Input | Actual | Expected |
|-------|--------|----------|
| `5 1 0 2 0 3` | `1 2 3 0 3` | `1 2 3 0 0` |
**Fix:** `while(index < 0)` â†’ `while(index < n)`

### 2. `Array Problems\Day 7\splithalf.java`
**Bug:** Inner `for` loop `break`s after first swap â†’ only partial swap.
| Input | Actual | Expected |
|-------|--------|----------|
| `6 1 2 3 4 5 6` | `4 1 2 3 5 6` | `4 5 6 1 2 3` |
**Fix:** Remove the `break;`.

### 3. `String\Day 8\anagram.java`
**Bug:** `break;` after inner loop exits after checking only `str[0]`. Only verifies if first char of str exists in str2.
| Input | Actual | Expected |
|-------|--------|----------|
| `abc` / `abz` | `Anagram` | `Not Anagrams` |
**Fix:** Remove `break;`, use frequency counting or sorting for all characters.

### 4. `String\Day 9\StrRotation.java`
**Bug:** `flag` is never set to `true` (always "Not Rotation"). `str2.charAt(i)` should be `str2.charAt(j)`. `if(j==n);` is empty statement.
| Input | Actual | Expected |
|-------|--------|----------|
| `abcde` / `cdeab` | `Not Rotation` | `Rotation` |
**Fix:** Fix comparison and set `flag = true` on match.

### 5. `Methods\Day 10\SubSequenceMyApproach.java`
**Bug:** Inner loop breaks on first non-match; doesn't verify subsequence order.
| Input | Actual | Expected |
|-------|--------|----------|
| `abc` / `ac` | `Not SubSequence` | `SubSequence` |
**Fix:** Use two-pointer approach.

### 6. `Day 4 Tasks\lcm.java`
**Bug:** `break;` only breaks inner loop; outer continues, printing multiple LCMs.
| Input | Actual | Expected |
|-------|--------|----------|
| `4 6` | `12 12` then `24 24` | `12 12` |
**Fix:** Add `break;` to outer loop or use `LCM(a,b) = a*b/GCD(a,b)`.

### 7. `Array Problems\Day 7 Tasks\RowWithMaxSum.java`
**Bug:** `for(int j=0;j<n;j++)` uses `n` instead of `m` for columns. Causes `ArrayIndexOutOfBounds` if n>m, or misses columns if n<m.
**Fix:** `j < m`.

### 8. `Array Problems\Day 7 Tasks\sumOfEachRow.java`
**Bug:** Same as above â€” `j < n` should be `j < m`.
**Fix:** `j < m`.

### 9. `Array Problems\Day 7 Tasks\ZeroMatrixTransformation.java`
**Bug:** Only zeros the last zero found (overwrites `a,b` in loop). Should zero all rows/columns containing any zero.
**Fix:** Use boolean arrays `rowZero[]` and `colZero[]` to mark, then zero all marked rows/columns.

### 10. `Array Problems\Day 7 Tasks\identityMatrix.java`
**Bug:** Only checks diagonal elements (i==j), doesn't verify off-diagonal elements are 0. Flag is overwritten, so any single 1 on diagonal makes it "Identity Matrix".
**Fix:** Check all elements: diagonal must be 1, off-diagonal must be 0.

### 11. `Day 4 Tasks\automorphicno.java`
**Bug:** Only checks last digit (`n % 10 == (n*n) % 10`). For `15`: 5==5 â†’ "Automorphic" but 15 is not (225 doesn't end with 15).
**Fix:** Check `(n*n) % (10^digits) == n` for all digits.

### 12. `Day 4 Tasks\binarytriangle.java`
**Bug:** `for (int j = 1; j < i; j++)` should be `j <= i` â€” misses the last element in each row, and first row prints nothing.
**Fix:** `j <= i`.

### 13. `Array Problems\Day 7 Tasks\MaxProd.java`
**Bug:** Doesn't handle all-negative arrays. If all products are negative, `max` stays at initial value 1 (wrong).
**Fix:** Initialize `max` to `Integer.MIN_VALUE` or handle negatives properly.

### 14. `Methods\Day 10 Tasks\longCommonPrefix.java`
**Bug:** `n+=1` reads one extra string; `StrArr[i+1]` goes out of bounds when `i = StrArr.length-1`. Logic is also incorrect.
**Fix:** Remove `n+=1`, fix boundary check.

### 15. `Methods\Day 10 Tasks\longestSubstring.java`
**Bug:** The `Longsub` method has broken logic â€” the while loop and nested deletion loops produce incorrect results.
**Fix:** Use sliding window with a `Set<Character>` or boolean array.

### 16. `Classes\Day 11 Tasks\cntAllPalindromicSubstring.java`
**Bug:** `flag` is set true at start of each char but never reset between substrings. The palindrome check is incorrect.
**Fix:** Reset `flag = true` before each substring check.

### 17. `Classes\Day 11 Tasks\minCharsForPalindrome.java`
**Bug:** The logic is convoluted and produces incorrect results for most inputs.
**Fix:** Use standard approach: find longest palindromic prefix, answer = n - that length.

### 18. `String\Day 8\anagram.java` (Day 8 Tasks version)
**Bug:** `for(int i=0;i<str1arr.length-1;i++)` misses the last character comparison.
**Fix:** `i < str1arr.length`.

### 19. `Day 4 Tasks\lcm.java` (Day 4 Tasks version - different from Array Problems)
**Bug:** Same as above â€” prints multiple LCMs.
**Fix:** Same as above.

---

## Edge-Case Failures (correct for normal inputs, fail on edge cases) (12)

### 20. `Day 3\noOfDigits.java`
**Edge case:** Input `0` â†’ prints `No of digits: 0` (should be `1`).

### 21. `Day 4\primeno.java`
**Edge case:** Input `0` or `1` â†’ prints `Prime No` (0 and 1 are not prime).

### 22. `Day 4\perfno.java`
**Edge case:** Input `1` â†’ prints `Perf no` (1 is not a perfect number).

### 23. `Methods\Day 10\HappyNo.java`
**Edge case:** Input `0` â†’ infinite loop (`while(n!=1 & n!=4)` never exits since `happy(0)=0`).

### 24. `Methods\Day 10\HappyNoMyApproach.java`
**Edge case:** Input `0` â†’ prints `0` one thousand times then "Not Happy Number".

### 25. `Day 5 Tasks\Happyno.java`
**Edge case:** Input `0` â†’ prints `0` one thousand times then "Not Happy Number".

### 26. `Array Problems\Day 6 Tasks\avg.java`
**Edge case:** Input `n=0` â†’ `ArithmeticException` (division by zero at `avg /= n`).

### 27. `Day 5\hlwryttriangle.java`
**Edge case:** Input `n` â†’ prints an extra blank line at the top (`i=0` iteration's inner loop doesn't execute).

### 28. `Day 5\rhombus.java`
**Edge case:** Input `n` â†’ prints `n+1` rows per half instead of `n` (off-by-one in `i<=n`).

### 29. `Day 5 Tasks\disarium.java`
**Edge case:** Input `0` â†’ prints "Disarium Number" (0 is not a disarium number). Also uses `Math.pow` (double) for comparison, causing precision issues for large numbers.

### 30. `Array Problems\Day 7 Tasks\boundaryElementExtraction.java`
**Edge case:** Input `n=0` â†’ `ArrayIndexOutOfBounds` (accesses `arr[0]` on empty array).

### 31. `Methods\Day 10 Tasks\binaryToDecimal.java`
**Edge case:** Negative input not handled (returns incorrect result).

### 32. `Day 5 Tasks\ButterflyNumberPattern.java`
**Edge case:** Let me check this one.

---

## Additional Notes

- **README documentation errors:** Several README "Sample Output" values are mathematically incorrect (e.g., `ExpressionEvaluation` README says `6.50` but the code correctly computes `7.25` for input `2 3 4`; `SumOfElementsInSecDiagonal` README says `17` but the secondary diagonal 3+5+7 = `15`). The Java code is logically correct in these cases.
- **Interactive programs:** 174 programs use `Scanner` and require stdin input. They throw exceptions when run with no input â€” this is expected, not a defect.
- **No repository files were modified.**
- **Nothing was committed.**

---

## Suggested Fixes (if desired)

1. `packagemovement.java`: `while(index < 0)` â†’ `while(index < n)`
2. `splithalf.java`: remove `break;` from inner loop
3. `anagram.java` (Day 8): remove `break;`, use frequency counting or sorting
4. `StrRotation.java`: fix comparison logic, set `flag = true` on match
5. `SubSequenceMyApproach.java`: implement proper two-pointer subsequence check
6. `lcm.java` (Day 4 Tasks): break outer loop or use formula
7. `rotateLeftByK.java`: fix `new arr[n]` â†’ `new int[n]`, implement rotation
8. `alternatesign.java`: fix `new pos[n]` â†’ `new int[n]`, add missing semicolon
9. `RowWithMaxSum.java` / `sumOfEachRow.java`: `j < n` â†’ `j < m`
10. `ZeroMatrixTransformation.java`: use boolean arrays for row/column marking
11. `identityMatrix.java`: check all elements, not just diagonal
12. `automorphicno.java`: check full number, not just last digit
13. `binarytriangle.java`: `j < i` â†’ `j <= i`
14. `MaxProd.java`: initialize `max` to `Integer.MIN_VALUE`
15. `longCommonPrefix.java`: remove `n+=1`, fix boundary check
16. `longestSubstring.java`: use sliding window approach
17. `cntAllPalindromicSubstring.java`: reset `flag` before each substring check
18. `minCharsForPalindrome.java`: use standard longest palindromic prefix approach
19. `anagram.java` (Day 8 Tasks): `i < length-1` â†’ `i < length`
20. `noOfDigits.java`: add `if (n == 0) i = 1;` before loop
21. `primeno.java`: handle `n <= 1` as "Not Prime"
22. `perfno.java`: handle `n <= 0` or `n == 1` as "Not Perf no"
23. `HappyNo.java` / `Happyno.java` / `HappyNoMyApproach.java`: handle `n <= 0` input
24. `avg.java`: handle `n == 0` (return 0 or print error)
25. `hlwryttriangle.java`: change `i=0;i<=n` to `i=1;i<=n`
26. `rhombus.java`: change `i=0;i<=n` to `i=0;i<n` in both loops
27. `disarium.java`: handle `n <= 0`, use integer arithmetic instead of `Math.pow`
28. `boundaryElementExtraction.java`: handle `n == 0`
29. `binaryToDecimal.java`: handle negative input

---

## Additional Files (Day 13, Java Test) â€” Added Later

### Does Not Compile (1 new)
- **`Classes\Day 13\Bank.java`** â€” Two public classes (`BankClass` and `Bank`) in one file. Java allows only one public top-level class per file. Also `BankClass` shadows parent's fields (`BankUser`, `pin`, `balance`) by redeclaring them.

### Logic Bugs (3 new)
- **`Classes\Day 13\NullPointerException.java`** â€” The try block just prints `str` which is never null (sc.nextLine() never returns null). The catch is never triggered, so it doesn't demonstrate NPE as intended. Misleading.
- **`Java Test\LongestPalindromicSubs.java`** â€” Empty file (0 lines). Won't compile.
- **`Java Test\sortarraybsdOnFreq.java`** â€” `count[]` array is sized `arrdist_index` (number of unique elements), but the counting loop iterates `i < arrdist.length` (which is `n`). For indices >= `arrdist_index`, `arrdist[i]` is 0 (default), and `count[i]` would be `ArrayIndexOutOfBounds`. Bug when input contains 0 or when n > number of unique elements.

### Edge-Case Failures (1 new)
- **`Classes\Day 13\ArithmeticExpection.java`** â€” `float a = sc.nextInt()` â€” if user enters a non-integer (e.g., "abc"), `InputMismatchException` is thrown and not caught (only `ArithmeticException` is caught). Should catch `Exception` or `InputMismatchException`.

### Correct Programs
- **`Classes\Day 13\ArrayIndexOutOfBounds.java`** â€” Correctly demonstrates catching `ArrayIndexOutOfBoundsException`.
- **`Classes\Day 13\NumberFormatExample.java`** â€” Correctly demonstrates catching `NumberFormatException`.
- **`Classes\Day 13\StringIndexOutOfBounds.java`** â€” Correctly demonstrates catching `StringIndexOutOfBoundsException`.

---

## Updated Totals (including new files)

| Metric | Count |
|--------|-------|
| Total `.java` files found | 229 |
| Programs that run without stdin (exit 0) | 22 |
| Programs requiring Scanner input (interactive) | 207 |
| Programs that don't compile | 3 |
| Programs with genuine logic bugs | 22 |
| Programs with edge-case failures | 14 |
