# 011. Maximum Sum of a Fixed-Length Subarray

Difficulty: Easy

## Problem

Find the greatest sum obtainable from exactly k consecutive entries of a non-null integer array. Return a long. The window size must be between 1 and the array length; otherwise throw IllegalArgumentException. Do not modify the input.

Example: [3, -2, 5, 1, 4], k = 3 gives 10 (from [5, 1, 4]).

## Approach

Calculate the sum of the first k elements and use it as the initial best. Each shift removes the outgoing element and adds the incoming element. Compare the resulting sum with best. Starting best at the first window is important: if every valid sum is negative, initializing best to zero would give the wrong answer.

The brute-force approach recomputes k elements for every window, taking O(nk) time in the worst case. A prefix sum array also works, but requires O(n) extra space. Sliding the same window maintains its sum with only two scalar operations per shift. Use long for sums to prevent int overflow.

## Dry run

Input: [3, -2, 5, 1, 4], k = 3.

| Window | Outgoing | Incoming | Sum | Best |
| --- | --- | --- | --- | --- |
| [3, -2, 5] | - | - | 6 | 6 |
| [-2, 5, 1] | 3 | 1 | 4 | 6 |
| [5, 1, 4] | -2 | 4 | 10 | 10 |

Output: 10.

## Code

[MaximumWindowSum.java](MaximumWindowSum.java)

## Test cases and edge cases

| Input | k | Expected |
| --- | --- | --- |
| [3, -2, 5, 1, 4] | 3 | 10 |
| [-5, -2, -8] | 2 | -7 |
| [7] | 1 | 7 |
| [2, 3, -1] | 3 | 4 |
| [0, 0, 0] | 2 | 0 |
| [Integer.MAX_VALUE, Integer.MAX_VALUE] | 2 | 4294967294 |
| [1, 2] | 0 | IllegalArgumentException |
| [] | 1 | IllegalArgumentException |

## Complexity

Time O(n): the first k elements are accumulated once, then each remaining element enters the window once. Auxiliary space O(1) for sum and best. Input is unchanged.

## Run

```sh
javac MaximumWindowSum.java
java -ea MaximumWindowSum
```

Expected output: 10, followed by "All 8 tests passed." The -ea flag enables assertions. The rejects helper checks invalid window sizes without terminating the test program.

## References

- [LeetCode: Maximum Average Subarray I (related fixed-window pattern)](https://leetcode.com/problems/maximum-average-subarray-i/)
- [USACO Guide: Two Pointers / Sliding Window](https://usaco.guide/silver/two-pointers)
- [Java Language Specification: Integer Operations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.2)
