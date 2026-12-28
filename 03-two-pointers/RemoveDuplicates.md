# 008. Remove Duplicates from a Sorted Array

Difficulty: Easy

## Problem

Given a non-null integer array sorted in nondecreasing order, compact its distinct values into the beginning of the same array in ascending order. Return their count k. The first k entries are the result; entries after that can contain any values. Do not allocate a second array in the solution. Return 0 for empty input.

## Approach

For nonempty input, the first value is distinct, so write starts at 1. The read pointer scans from index 1 to the end. Compare each scanned value to a[write - 1], the last distinct value kept. When these differ, write the new value at a[write] and increase write. Otherwise skip it. Return write at the end.

All repeated values are consecutive because the input is sorted. A set could keep track of seen values, but uses additional memory. The read/write technique compacts the unique prefix without an extra array. The test helper uses Arrays.copyOf only to inspect this prefix, not inside the solution.

## Dry run

Array: [-2, -2, 1, 1, 4, 7, 7], start write = 1.

| Read index | Read value | Action | write after |
| --- | --- | --- | --- |
| 1 | -2 | Skip | 1 |
| 2 | 1 | Store at index 1 | 2 |
| 3 | 1 | Skip | 2 |
| 4 | 4 | Store at index 2 | 3 |
| 5 | 7 | Store at index 3 | 4 |
| 6 | 7 | Skip | 4 |

The result is k = 4 and prefix [-2, 1, 4, 7]. The physical array length stays 7.

## Code

[RemoveDuplicates.java](RemoveDuplicates.java)

## Test cases and edge cases

| Array | Expected k | Expected prefix |
| --- | --- | --- |
| [-2, -2, 1, 1, 4, 7, 7] | 4 | [-2, 1, 4, 7] |
| [] | 0 | [] |
| [5] | 1 | [5] |
| [1, 1, 1] | 1 | [1] |
| [-3, 0, 8] | 3 | [-3, 0, 8] |
| [0, 0, 2, 2] | 2 | [0, 2] |

## Complexity

Time O(n), extra space O(1) for uniquePrefix. The array copies in the test helper are not part of the solution complexity.

## Run

```sh
javac RemoveDuplicates.java
java -ea RemoveDuplicates
```

Expected output:

```text
k = 4
[-2, 1, 4, 7]
All 6 tests passed.
```

## References

- [LeetCode: Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- [Java Language Specification: Arrays](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html)
