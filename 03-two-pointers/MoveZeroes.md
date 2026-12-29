# 009. Move Zeroes

Difficulty: Easy

## Problem

Rearrange a non-null integer array so that the existing nonzero values appear first, in their original order, and all zeros appear after them. Modify the original array rather than creating another array. An empty array remains empty.

Example: [0, 4, 0, -2, 9] becomes [4, -2, 9, 0, 0].

## Approach

The read pointer scans each value from left to right. The write pointer marks the next place to store a nonzero value. Copy each nonzero value to the write position and advance write. After reading the entire array, fill the remaining positions with zero.

Before each read, the first write entries contain all nonzero values seen so far, in order. Since write never moves ahead of read, copying cannot overwrite an unread element. A temporary list would need extra space; repeatedly shifting values left can take quadratic time. Here we use two linear passes and constant extra space.

## Dry run

Input: [0, 4, 0, -2, 9], write starts at 0.

| Read index | Value | Action | write after |
| --- | --- | --- | --- |
| 0 | 0 | Skip | 0 |
| 1 | 4 | Store at index 0 | 1 |
| 2 | 0 | Skip | 1 |
| 3 | -2 | Store at index 1 | 2 |
| 4 | 9 | Store at index 2 | 3 |

Then fill indices 3 and 4 with zero. Output: [4, -2, 9, 0, 0].

## Code

[MoveZeroes.java](MoveZeroes.java)

## Test cases and edge cases

| Input | Expected result |
| --- | --- |
| [0, 4, 0, -2, 9] | [4, -2, 9, 0, 0] |
| [] | [] |
| [0] | [0] |
| [0, 0] | [0, 0] |
| [4, -2, 9] | [4, -2, 9] |
| [1, 0, 1] | [1, 1, 0] |
| [0, -1] | [-1, 0] |

## Complexity

Time O(n): the read pass visits every element, and the fill pass visits at most n positions. Extra space O(1): just the pointer variables. The test arrays are not part of the method's space complexity.

## Run

```sh
javac MoveZeroes.java
java -ea MoveZeroes
```

Expected output:

```text
[4, -2, 9, 0, 0]
All 7 tests passed.
```

The check method calls the solution and compares its array with the expected result. An assertion fails if that comparison is false; -ea enables the checks.

## References

- [LeetCode: Move Zeroes](https://leetcode.com/problems/move-zeroes/)
- [Java Language Specification: Arrays](https://docs.oracle.com/javase/specs/jls/se21/html/jls-10.html)
