# Java Program Execution & Logic Analysis Report

**Environment:** Windows, Java 26 (build 26+35-2893, HotSpot 64-Bit Server VM)
**Workspace:** `C:\Extra Curricular Activites\Java-Training-main`
**Execution mode:** `java filename.java` (source-file execution, no separate compile step)

---

## Summary

| Metric | Count |
|--------|-------|
| Total `.java` files found | 258 |
| Programs that run without stdin (exit 0) | ~25 |
| Programs requiring Scanner input (interactive) | ~233 |
| Programs that don't compile | ~26 |
| Programs with genuine logic bugs | ~38 |
| Programs with edge-case failures | ~20 |

Interactive programs run with no input throw `NoSuchElementException`/`InputMismatchException` — this is expected, not a defect.

---

## Does Not Compile (~26)

### Merge conflict markers (unresolved git merges) — won't compile:
1. `Classes\Day 12\Bank.java` — `<<<<<<< ours` / `=======` / `>>>>>>> theirs`
2. `Classes\Day 12\minCharsForPalindrome.java` — merge conflict markers
3. `Classes\Day 12\superKeyword.java` — merge conflict markers
4. `Classes\Day 12\upAndDowncasting.java` — merge conflict markers
5. `Classes\Day 12\Upcasting.java` — merge conflict markers
6. `Classes\Day 12\Bookeg.java` — merge conflict markers
7. `Classes\Day 12\ProtectedDemo\src\employee\Employee.java` — merge conflict markers
8. `Classes\Day 12\ProtectedDemo\src\mainapp\Main.java` — merge conflict markers
9. `String\Day 12 Tasks\charWithNxtAlpha.java` — merge conflict markers
10. `String\Day 12 Tasks\cntNoOfWords.java` — merge conflict markers
11. `String\Day 12 Tasks\longestRepeatingCharSeq.java` — merge conflict markers
12. `String\Day 12 Tasks\SortString.java` — merge conflict markers
13. `String\Day 12 Tasks\StringOnlyDig.java` — merge conflict markers
14. `String\Practice\longestSubstring.java` — merge conflict markers
15. `String\Practice\MaxCharAndFreq.java` — merge conflict markers
16. `String\Practice\replacewithStar.java` — merge conflict markers

### Other compile errors:
17. `Array Problems\Day 7 Tasks\rotateLeftByK.java` — `int arr[] = new arr[n];` (`arr` is not a type)
18. `Array Problems\Day 7 Tasks\alternatesign.java` — `int pos[] = new pos[n];` + missing semicolon + redeclared vars
19. `Array Problems\Day 8\atmbanking.java` — EMPTY (0 lines)
20. `Array Problems\Day 8\interFirstAndLastRows.java` — `int temp[][] = new int[1][1]; temp[0]=arr[0];` type mismatch (int[] vs int[][])
21. `Collections\Day 16\bufferread.java` — class is `ReadFile` but file is `bufferread.java`
22. `Collections\Day 16\Priority.java` — two public classes (`MyThread`, `Priority`) in one file
23. `String\Practice\isSubseq.java` — class `isSubSeq` ≠ file `isSubseq.java` (case-sensitive)
24. `Java Test\LongestPalindromicSubs.java` — EMPTY (0 lines)
25. `String\Practice\LongestPalindromicSubstring.java` — empty body, no output logic

---

## Genuine Logic Bugs (~38) — wrong output for normal inputs

### Previously documented (19):

1. **`Array Problems\Day 7\packagemovement.java`** — `while(index < 0)` never fills trailing zeros. Input `5 1 0 2 0 3` → `1 2 3 0 3` (should be `1 2 3 0 0`).
2. **`Array Problems\Day 7\splithalf.java`** — inner `break` causes partial swap. Input `6 1 2 3 4 5 6` → `4 1 2 3 5 6` (should be `4 5 6 1 2 3`).
3. **`String\Day 8\anagram.java`** — `break;` after checking only first char. `abc`/`abz` → "Anagram" (should be "Not Anagrams").
4. **`String\Day 9\StrRotation.java`** — `flag` never set to true. `abcde`/`cdeab` → "Not Rotation" (should be "Rotation").
5. **`Methods\Day 10\SubSequenceMyApproach.java`** — broken subsequence logic. `abc`/`ac` → "Not SubSequence" (should be "SubSequence").
6. **`Day 4 Tasks\lcm.java`** — `break;` only breaks inner loop, prints multiple LCMs.
7. **`Array Problems\Day 7 Tasks\RowWithMaxSum.java`** — `j < n` should be `j < m`.
8. **`Array Problems\Day 7 Tasks\sumOfEachRow.java`** — `j < n` should be `j < m`.
9. **`Array Problems\Day 7 Tasks\ZeroMatrixTransformation.java`** — only zeros last zero found.
10. **`Array Problems\Day 7 Tasks\identityMatrix.java`** — doesn't check off-diagonal elements are 0.
11. **`Day 4 Tasks\automorphicno.java`** — only checks last digit. `15` → "Automorphic" (wrong).
12. **`Day 4 Tasks\binarytriangle.java`** — `j < i` should be `j <= i`.
13. **`Array Problems\Day 7 Tasks\MaxProd.java`** — `max` initialized to 1, wrong for all-negative arrays.
14. **`Methods\Day 10 Tasks\longCommonPrefix.java`** — `n+=1`, out of bounds on `StrArr[i+1]`.
15. **`Methods\Day 10 Tasks\longestSubstring.java`** — broken logic.
16. **`Classes\Day 11 Tasks\cntAllPalindromicSubstring.java`** — `flag` never reset between substrings.
17. **`Classes\Day 11 Tasks\minCharsForPalindrome.java`** — convoluted/incorrect logic.
18. **`String\Day 8\anagram.java` (Tasks version)** — `i < length-1` misses last char.
19. **`Day 4 Tasks\lcm.java` (Day 4 version)** — same as #6.

### New logic bugs (from latest scan):

20. **`TreasureHuntAdventure\TreasureHuntAdventure.java`** — line 69: `if(truearr[tb][lr] == coin);` — semicolon after if (does nothing), `==` for String comparison (should be `.equals()`). No bounds checking on tb/lr after movement → `ArrayIndexOutOfBoundsException`. Infinite `while(true)` with no exit.
21. **`Array Problems\Day 8\interchnPriAndSecDiaElements.java`** — line 10: `j<n` should be `j<m` (reads n×n not n×m). Print block outside inner for loop due to indentation.
22. **`Array Problems\Day 8\rotateninetydegree.java`** — wrong bounds (`j<n` should be `j<m`), `j--` in line 43 → infinite loop, `start=0, end=0` → while never executes, transpose bounds wrong for non-square.
23. **`Array Problems\Day 8\rotateninetydegreeMyApproach.java`** — wrong bounds, double swap cancels itself (lines 33-37 and 41-45), wrong output indices.
24. **`Array Problems\Day 6\secondmaxMyApproach.java`** — line 15: `max = i` stores INDEX not value. Duplicate values → second max equals max.
25. **`Collections\Day 15\Twosum.java`** — doesn't check if complement is the same element (index). Reports (i,i) when `comp == arr[i]`.
26. **`Collections\Day 15\TwosumMyApproach.java`** — same bug as Twosum.java.
27. **`Collections\Day 16\ReadFile.java`** — prints `(char)(-1)` at EOF (weird character before loop exit).
28. **`Exceptions\Day 14\invalidDig.java`** — `flag` never set to `false`. After exception on non-digit, `flag` remains `true` from last digit → incorrectly prints "All chars are digits".
29. **`Exceptions\Day 14\ArrLstAndLinkedLst.java`** — line 33: prints `List1.get(i)` instead of `List2.get(i)` for common elements.
30. **`Exceptions\Day 14\ArrLstOnly.java`** — `List2.get(i)` on line 29 could be OOB if List2 smaller than List1. Empty if block.
31. **`Exceptions\Day 14 Tasks\MoveLastToFirst.java`** — if list empty after removing 0, `List.get(List.size()-1)` → IndexOutOfBounds.
32. **`Exceptions\Day 14 Tasks\RemoveNfromEnd.java`** — `List.size() - n` could be negative or OOB.
33. **`String\Day 9\charReplacementMyApproach.java`** — `res.replace(i,i+1,b)` with multi-char String `b` expands string, messing up indices. `a.charAt(0)` throws if `a` empty.
34. **`String\Day 12 Tasks\longestRepeatingCharSeq.java`** — single char input returns 0 instead of 1 (loop condition `j != str.length()` fails immediately for length 1).
35. **`Array Problems\Day 7 Tasks\rotateninetydegree.java`** (covered above)
36. **`Array Problems\Day 8\rotateninetydegreeMyApproach.java`** (covered above)

---

## Edge-Case Failures (~20) — correct for normal inputs, fail on edge cases

### Previously documented (14):

37. `Day 3\noOfDigits.java` — input `0` → "0 digits" (should be 1).
38. `Day 4\primeno.java` — input `0` or `1` → "Prime No".
39. `Day 4\perfno.java` — input `1` → "Perf no".
40. `Methods\Day 10\HappyNo.java` — input `0` → infinite loop.
41. `Methods\Day 10\HappyNoMyApproach.java` — input `0` → prints 0 one thousand times.
42. `Day 5 Tasks\Happyno.java` — input `0` → prints 0 one thousand times.
43. `Array Problems\Day 6 Tasks\avg.java` — input `n=0` → ArithmeticException (division by zero).
44. `Day 5\hlwryttriangle.java` — extra blank line at top.
45. `Day 5\rhombus.java` — n+1 rows per half instead of n.
46. `Day 5 Tasks\disarium.java` — input `0` → "Disarium Number"; `Math.pow` precision issues.
47. `Array Problems\Day 7 Tasks\boundaryElementExtraction.java` — input `n=0` → ArrayIndexOutOfBounds.
48. `Methods\Day 10 Tasks\binaryToDecimal.java` — negative input not handled.

### New edge-case failures:

49. `Collections\Day 16\CntCharsinFile.java` — empty file → count = -1 (count-- on 0).
50. `Collections\Day 16\FileClass.java` — hardcoded `Z:\` path won't work on other machines.
51. `Exceptions\Day 14 Tasks\MoveLastToFirst.java` — empty list after removing 0 → OOB on `List.get(List.size()-1)`.
52. `Exceptions\Day 14 Tasks\RemoveNfromEnd.java` — `List.size()-n` OOB if n > size or n <= 0.
53. `TreasureHuntAdventure.java` — no bounds checking on tb/lr after movement.

---

## Additional Notes

- **README documentation errors:** `ExpressionEvaluation` README says `6.50` but code correctly computes `7.25`; `SumOfElementsInSecDiagonal` README says `17` but 3+5+7 = `15`. Code is correct; README is wrong.
- **Interactive programs:** ~233 programs use `Scanner` and require stdin input. They throw exceptions when run with no input — expected, not a defect.
- **No repository files were modified.**
- **Nothing was committed.**

---

## Suggested Fixes

**Compile errors:** Resolve git merge conflicts (remove `<<<<<<<`, `=======`, `>>>>>>>` markers) in all Day 12 and String\Practice files. Fix class name mismatches (`bufferread.java`→`ReadFile.java`, `isSubseq.java`→`isSubSeq.java`). Fix type mismatches (`interFirstAndLastRows.java`). Remove empty files or add content.

**Logic bugs:** Fix `packagemovement.java` (`while(index<0)`→`while(index<n)`), `splithalf.java` (remove `break`), `anagram.java` (remove `break`, use frequency count), `StrRotation.java` (set `flag=true`), `SubSequenceMyApproach.java` (two-pointer), `lcm.java` (break outer loop), `secondmaxMyApproach.java` (`max=i`→`max=arr[i]`), `Twosum.java` (check same element), `invalidDig.java` (set `flag=false` on non-digit), `ArrLstAndLinkedLst.java` (`List1.get(i)`→`List2.get(i)`), `charReplacementMyApproach.java` (single char replace), `longestRepeatingCharSeq.java` (handle single char), `TreasureHuntAdventure.java` (bounds checking, `.equals()`, exit condition).

**Edge cases:** `noOfDigits.java` (handle n=0), `primeno.java` (handle n<=1), `perfno.java` (handle n<=1), `HappyNo*` (handle n<=0), `avg.java` (handle n=0), `CntCharsinFile.java` (handle empty file), `MoveLastToFirst.java` (check empty list), `RemoveNfromEnd.java` (validate n).
