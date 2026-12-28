# 007. Pair Sum in a Sorted Array

Difficulty: Easy

## Problem

Given a non-null integer array sorted in nondecreasing order and a long target, find two different positions whose values add to target. Return their zero-based indices in ascending order, or [-1, -1] if there is no pair. Any valid pair is acceptable. Do not modify the input array.

## Approach

Place left at the start and right at the end. Calculate their sum, promoting the first operand to long before addition. If the sum equals target, the pair is found. If the sum is smaller, even the largest remaining value cannot form the target with left; move left forward. If the sum is larger, even the smallest remaining value cannot form the target with right; move right backward. Stop when the pointers meet or cross.

A nested-loop scan would take O(n²) time. Using the sorted property avoids checking every combination.

## Dry run

Array: [-4, 1, 3, 6, 10], target: 9.

| Left | Right | Values | Sum | Decision |
| --- | --- | --- | --- | --- |
| 0 | 4 | -4, 10 | 6 | Move left to 1 |
| 1 | 4 | 1, 10 | 11 | Move right to 3 |
| 1 | 3 | 1, 6 | 7 | Move left to 2 |
| 2 | 3 | 3, 6 | 9 | Return [2, 3] |

## Code

[SortedPairSum.java](SortedPairSum.java)

## Test cases and edge cases

| Array | Target | Expected indices |
| --- | --- | --- |
| [-4, 1, 3, 6, 10] | 9 | [2, 3] |
| [-4, 1, 3, 6, 10] | 6 | [0, 4] |
| [-4, 1, 3, 6, 10] | 8 | [-1, -1] |
| [2, 2] | 4 | [0, 1] |
| [] | 0 | [-1, -1] |
| [2] | 4 | [-1, -1] |
| [2147483647, 2147483647] | 4294967294 | [0, 1] |

## Complexity

Time O(n), since the gap shrinks by one per unsuccessful step. Extra space O(1), including the two-element return array.

## Run

```sh
javac SortedPairSum.java
java -ea SortedPairSum
```

Expected output: [2, 3], followed by All 7 tests passed. Enable assertions with -ea.

## References

- [USACO Guide: Two Pointers](https://usaco.guide/silver/two-pointers)
- [Java Language Specification: Additive Operators](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.18.2)
