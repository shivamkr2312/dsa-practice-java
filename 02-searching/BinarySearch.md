# 005. Binary Search in a Sorted Array

Difficulty: Easy

## Problem

Given a non-null integer array sorted in nondecreasing order and a target, return any zero-based index at which the target occurs; return -1 if absent. Do not modify the array. If the array contains duplicate matches, any matching index is valid.

## Approach

Keep an inclusive candidate interval [low, high]. Start at 0 and n - 1. Inspect its midpoint. If the value matches, return that index. If the value is smaller than target, ignore the midpoint and everything to its left. Otherwise ignore the midpoint and everything to its right. When low exceeds high, no candidate remains.

The midpoint expression low + (high - low) / 2 avoids adding two potentially large indices. Unlike linear search (Problem 003), binary search needs sorted input and discards half the remaining candidates each step.

## Dry run

Array: [-7, -2, 1, 4, 9, 12], target: 9.

| Low | High | Mid | Value | Decision |
| --- | --- | --- | --- | --- |
| 0 | 5 | 2 | 1 | Set low = 3 |
| 3 | 5 | 4 | 9 | Return 4 |

## Code

[BinarySearch.java](BinarySearch.java)

## Test cases

| Array | Target | Expected index |
| --- | --- | --- |
| [-7, -2, 1, 4, 9, 12] | 9 | 4 |
| [-7, -2, 1, 4, 9, 12] | -7 | 0 |
| [-7, -2, 1, 4, 9, 12] | 12 | 5 |
| [-7, -2, 1, 4, 9, 12] | 3 | -1 |
| [] | 2 | -1 |
| [5] | 5 | 0 |
| [1, 2, 2, 2, 3] | 2 | Any of 1, 2, 3 |

## Complexity

Best-case O(1) time; worst-case O(log n) time for nonempty input, because each unsuccessful comparison removes about half the interval. O(1) extra space. The empty array returns in O(1) time.

## Run

```sh
javac BinarySearch.java
java -ea BinarySearch
```

Expected: 4, then All 7 tests passed. The -ea option enables assertions.

## References

- [Princeton Algorithms: BinarySearch](https://algs4.cs.princeton.edu/code/javadoc/edu/princeton/cs/algs4/BinarySearch.html)
- [Oracle Java SE 21 Arrays.binarySearch](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#binarySearch(int%5B%5D,int))
