# 012. Minimum Length with Sum at Least Target

Difficulty: Medium

## Problem

For a non-null array of strictly positive integers and a strictly positive long target, find the length of the shortest contiguous section whose sum reaches or exceeds target. Return zero if no section qualifies. An empty array returns zero. Negative or zero elements and nonpositive targets are outside this method's contract.

Example: [2, 1, 6, 1, 4], target = 7 gives 2.

## Approach

Expand the window by moving right and adding each value. Whenever the sum reaches the target, record its length if it improves best, then remove the leftmost value and advance left. Repeat shrinking until the sum is too small. The sentinel best = 0 means no qualifying window has been found.

With positive entries, extending right cannot decrease the sum and shrinking from the left decreases it. Once a particular left boundary forms a qualifying window, future windows starting there can only be longer; it is safe to discard that boundary. This argument does not hold for arbitrary negative entries. Enumerating all sections needs O(n²) time; the window method visits each index at most twice.

## Dry run

Input: [2, 1, 6, 1, 4], target = 7.

| Right | Added | Sum before shrinking | Shrinking actions | Best |
| --- | --- | --- | --- | --- |
| 0 | 2 | 2 | None | 0 |
| 1 | 1 | 3 | None | 0 |
| 2 | 6 | 9 | Length 3; remove 2. Length 2; remove 1 | 2 |
| 3 | 1 | 7 | Length 2; remove 6 | 2 |
| 4 | 4 | 5 | None | 2 |

Output: 2. A qualifying section is [1, 6].

## Code

[MinimumWindowLength.java](MinimumWindowLength.java)

## Test cases and edge cases

| Input | Target | Expected |
| --- | --- | --- |
| [2, 1, 6, 1, 4] | 7 | 2 |
| [2, 9, 1] | 8 | 1 |
| [1, 2, 3] | 10 | 0 |
| [2, 3, 4] | 9 | 3 |
| [] | 1 | 0 |
| [4] | 4 | 1 |
| [2, 2, 2, 2] | 5 | 3 |
| [Integer.MAX_VALUE, Integer.MAX_VALUE] | 4294967294 | 2 |

## Complexity

Time O(n) amortized: right advances n times, and left can advance at most n times in total, although the loops are nested. Auxiliary space O(1). Use long for sum and target; input remains unchanged.

## Run

```sh
javac MinimumWindowLength.java
java -ea MinimumWindowLength
```

Expected output: 2, followed by "All 8 tests passed." The -ea flag enables assertions.

## References

- [LeetCode: Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
- [USACO Guide: Two Pointers / Sliding Window](https://usaco.guide/silver/two-pointers)
- [Java Language Specification: Integer Operations](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2.2)
