# 003. Linear Search (First Matching Index)

Difficulty: Easy

## Problem

Given a non-null integer array (not necessarily sorted) and a target integer, return the zero-based index of the first occurrence of the target. Return -1 if no element matches. Do not change the array.

## Approach

Scan the array from left to right. At each index compare the element with the target. Return the index immediately on a match. If the loop finishes without a match, return -1. The earliest return is the first occurrence even when values repeat.

A binary search would need sorted input; sorting an unsorted array first could change original positions. Linear search preserves them without preprocessing.

## Dry run

Array: [9, 4, 7, 4, -2], target: 4.

| Index | Element | Decision |
| --- | --- | --- |
| 0 | 9 | Not equal; continue |
| 1 | 4 | Match; return 1 |

Stop before the later 4. Expected output: 1.

## Code

[LinearSearch.java](LinearSearch.java)

## Test cases and edge cases

| Array | Target | Expected index |
| --- | --- | --- |
| [9, 4, 7, 4, -2] | 4 | 1 |
| [9, 4, 7, 4, -2] | 9 | 0 |
| [9, 4, 7, 4, -2] | -2 | 4 |
| [9, 4, 7, 4, -2] | 6 | -1 |
| [] | 4 | -1 |
| [5] | 5 | 0 |

## Complexity

Best-case time O(1) (first element matches); worst-case O(n) (last element or no match). Extra space O(1).

## Run

```sh
javac LinearSearch.java
java -ea LinearSearch
```

The -ea option enables assertions. Expected output:

```text
1
All 6 tests passed.
```

## References

- [NIST Dictionary of Algorithms and Data Structures: Linear search](https://xlinux.nist.gov/dads/HTML/linearSearch.html)
- [Oracle Java tutorial: Arrays](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
