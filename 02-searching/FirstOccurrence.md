# 006. First Occurrence in a Sorted Array

Difficulty: Easy

## Problem

Given a non-null integer array sorted in nondecreasing order, return the zero-based index of the first occurrence of a target; return -1 if absent. Preserve the array. Unlike problem 005, a later duplicate is not a correct answer.

## Approach

Find the lower bound: the first index whose element is at least the target, or n when there is none. Use boundaries low = 0 and high = n. Search the half-open interval [low, high). If a[mid] is smaller than target, set low = mid + 1. Otherwise set high = mid instead of returning; an earlier match may exist. When low == high, this index is the lower bound. Return it only if it is in bounds and the value equals target.

The invariant is that indices below low have values smaller than target, and indices at or above high (if any) have values at least target. Both boundaries move toward the lower bound, and the interval shrinks.

## Dry run

Array: [-3, 2, 2, 2, 8, 10], target: 2.

| Low | High | Mid | Value | Decision |
| --- | --- | --- | --- | --- |
| 0 | 6 | 3 | 2 | high = 3 |
| 0 | 3 | 1 | 2 | high = 1 |
| 0 | 1 | 0 | -3 | low = 1 |

Now low = high = 1 and a[1] == 2; return 1.

## Code

[FirstOccurrence.java](FirstOccurrence.java)

## Test cases

| Array | Target | Expected index |
| --- | --- | --- |
| [-3, 2, 2, 2, 8, 10] | 2 | 1 |
| [-3, 2, 2, 2, 8, 10] | 10 | 5 |
| [-3, 2, 2, 2, 8, 10] | 5 | -1 |
| [-3, 2, 2, 2, 8, 10] | -4 | -1 |
| [-3, 2, 2, 2, 8, 10] | 11 | -1 |
| [] | 2 | -1 |
| [7, 7, 7] | 7 | 0 |

## Complexity

O(log n) time for nonempty input and O(1) extra space. The final equality check is constant time. An empty input takes O(1) time.

## Run

```sh
javac FirstOccurrence.java
java -ea FirstOccurrence
```

Expected: 1, then All 7 tests passed. The -ea option enables assertions.

## References

- [Princeton Competitive Programming: Binary Search](https://competitive-programming.cs.princeton.edu/spring25/week2_learn)
- [Oracle Java SE 21 Arrays.binarySearch (duplicates are not guaranteed to return the first match)](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html#binarySearch(int%5B%5D,int))
