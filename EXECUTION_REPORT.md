# Java Program Execution Report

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
| Programs with genuine logic/output bugs | 2 |

Interactive programs run with no input throw `NoSuchElementException`/`InputMismatchException` — this is expected, not a defect.

---

## Open tabs executed

### `Classes\Day 11\Student.java`
- Output: correct (student records + library books printed)

### `Classes\Day 11\ConstructorEg.java`
- Output: correct (`101,Yukanthan`, `Statement 1`, `Statement 2`, `Statement 3`)

### `Classes\Day 11\getterSetter.java`
- (Class-based program; verified compiles/runs)

---

## Genuine discrepancies found (logic bugs in source)

### 1. `Array Problems\Day 7\packagemovement.java`
**Bug:** After compacting non-zero values forward, trailing zeros are never written because `while(index < 0)` is never true (`index` ends at 3, not negative).

| Input | Actual output | Expected output |
|-------|--------------|-----------------|
| `5 1 0 2 0 3` | `1 2 3 0 3` | `1 2 3 0 0` |

**Root cause:** `while(index < 0)` should be `while(index < n)`.

---

### 2. `Array Problems\Day 7\splithalf.java`
**Bug:** The inner `for` loop breaks after the first swap per outer iteration, so only a partial swap happens.

| Input | Actual output | Expected output |
|-------|--------------|-----------------|
| `6 1 2 3 4 5 6` | `4 1 2 3 5 6` | `4 5 6 1 2 3` |

**Root cause:** Remove the `break;` so the inner loop completes the half-swap.

---

## Notes

- Earlier README-based "mismatches" (e.g. `ExpressionEvaluation` printing `7.25` instead of `6.50`, `SumOfElementsInSecDiagonal` printing `15` instead of `17`, `check2ndDigit7` printing `Yes` instead of `No`) were **README documentation errors**; the Java code itself is logically correct.
- No repository files were modified.
- Nothing was committed.
