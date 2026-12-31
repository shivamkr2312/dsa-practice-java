# 014. Pair Sum in an Unsorted Array

Difficulty: Easy

## Problem

Given a non-null integer array in any order and a long target, find two different positions whose values add to target. Return zero-based indices in ascending order, or [-1, -1] if no pair exists. Any valid pair is acceptable. Do not reorder or modify the input.

Example: [8, 3, 1, 5], target = 6 returns [2, 3].

## Approach

Use a HashMap from each earlier value to its first index. At position i, calculate needed = target - a[i]. If the map has an index for needed, return that index and i. Otherwise record the current value and index. Checking before insertion ensures the same position is never used twice. putIfAbsent keeps the earliest index when a value repeats.

The opposite-end pointers in Problem 007 require sorted data, which this array lacks. Sorting can lose the original indices unless extra information is stored. A nested loop costs O(n²); the hash map finds earlier complements without repeated scans. Long arithmetic avoids int overflow. A target outside the sum range of two int values is rejected before subtraction.

## Dry run

Input: [8, 3, 1, 5], target = 6.

| i | Value | Needed | Map before | Decision |
| --- | --- | --- | --- | --- |
| 0 | 8 | -2 | {} | Store 8:0 |
| 1 | 3 | 3 | {8:0} | Store 3:1 |
| 2 | 1 | 5 | {8:0, 3:1} | Store 1:2 |
| 3 | 5 | 1 | {8:0, 3:1, 1:2} | Return [2, 3] |

The keys shown are values, and the entries after colons are their indices. Map order is illustrative.

## Code

[UnsortedPairSum.java](UnsortedPairSum.java)

## Test cases and edge cases

| Input | Target | Expected |
| --- | --- | --- |
| [8, 3, 1, 5] | 6 | [2, 3] |
| [4, 4] | 8 | [0, 1] |
| [-4, 8, 1] | -3 | [0, 2] |
| [3] | 6 | [-1, -1] |
| [] | 0 | [-1, -1] |
| [2, 4, 8] | 3 | [-1, -1] |
| [Integer.MAX_VALUE, Integer.MAX_VALUE] | 4294967294 | [0, 1] |
| [Integer.MAX_VALUE, Integer.MAX_VALUE] | Long.MIN_VALUE | [-1, -1] |

## Complexity

Expected time O(n) under ordinary hash distribution and amortized insertion costs. Auxiliary space O(n) for the map, and O(1) for the two returned indices. The method never changes the array.

## Run

```sh
javac UnsortedPairSum.java
java -ea UnsortedPairSum
```

Expected output: [2, 3], followed by "All 8 tests passed." The -ea flag enables assertions.

## References

- [LeetCode: Two Sum](https://leetcode.com/problems/two-sum/)
- [Java HashMap API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashMap.html)
