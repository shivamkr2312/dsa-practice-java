# 010. Squares of a Sorted Array

Difficulty: Easy

## Problem

Take a non-null integer array sorted from smallest to largest. Create a new array containing each value multiplied by itself, arranged from smallest square to largest square. Do not change the original array. Return a long[] so the result can hold the square of any Java int value. Empty input returns an empty array.

Example: [-5, -2, 0, 3, 4] becomes [0, 4, 9, 16, 25].

## Approach

Squaring and sorting the result would cost O(n log n). Instead, the largest square among remaining sorted values must belong to one of the two endpoints: every middle value lies between them and cannot have a greater absolute magnitude than both endpoints.

Start left at the first index and right at the last. Compare the two squares. Put the larger square in the last available position of the result, move its pointer inward and continue filling from right to left. When equal, either endpoint is safe. Convert to long before multiplication: (long) a[left] * a[left] performs the multiplication in long arithmetic and avoids int overflow.

## Dry run

Input: [-5, -2, 0, 3, 4].

| left | right | Squares | Write at | Value |
| --- | --- | --- | --- | --- |
| 0 | 4 | 25, 16 | 4 | 25 |
| 1 | 4 | 4, 16 | 3 | 16 |
| 1 | 3 | 4, 9 | 2 | 9 |
| 1 | 2 | 4, 0 | 1 | 4 |
| 2 | 2 | 0, 0 | 0 | 0 |

Output: [0, 4, 9, 16, 25].

## Code

[SortedSquares.java](SortedSquares.java)

## Test cases and edge cases

| Input | Expected result |
| --- | --- |
| [-5, -2, 0, 3, 4] | [0, 4, 9, 16, 25] |
| [] | [] |
| [-3] | [9] |
| [-6, -3, -1] | [1, 9, 36] |
| [1, 2, 5] | [1, 4, 25] |
| [-2, 0, 2] | [0, 4, 4] |
| [Integer.MIN_VALUE, Integer.MAX_VALUE] | [4611686014132420609, 4611686018427387904] |

## Complexity

Time O(n): one position is filled at every step. Output space O(n) for the returned array; auxiliary space O(1) apart from that output. The input array is not changed.

## Run

```sh
javac SortedSquares.java
java -ea SortedSquares
```

Expected output:

```text
[0, 4, 9, 16, 25]
All 7 tests passed.
```

Arrays.equals compares corresponding values, not array references. Use -ea to enable the assertions.

## References

- [LeetCode: Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)
- [Java Language Specification: Multiplication Operator](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.17.1)
