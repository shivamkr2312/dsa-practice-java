# 004. Prefix Sum for Range Queries

Difficulty: Easy

## Problem

Given a non-null integer array that stays unchanged, preprocess it so that the sum of any inclusive zero-based interval [left, right] can be returned efficiently. Build may accept an empty array, but a query must satisfy 0 <= left <= right < n. Reject an invalid query. Use long for sums to avoid overflowing int.

## Approach

Store prefix[i] as the total of the first i elements. Start prefix[0] = 0, then build each next entry with prefix[i + 1] = prefix[i] + a[i]. For an inclusive query, subtract the sum of elements before left from the sum through right: prefix[right + 1] - prefix[left].

A direct loop needs up to O(n) per query and no table. Prefix sums cost O(n) once, then O(1) per query. Use them for many queries over an unchanged array. Rebuild the table if the array changes.

## Dry run

Original array: [6, -2, 4, 3, -1].

| Count i | Added value | prefix[i] |
| --- | --- | --- |
| 0 | None | 0 |
| 1 | 6 | 6 |
| 2 | -2 | 4 |
| 3 | 4 | 8 |
| 4 | 3 | 11 |
| 5 | -1 | 10 |

For [1, 3], sum is prefix[4] - prefix[1] = 11 - 6 = 5. Direct check: -2 + 4 + 3 = 5.

## Code

[PrefixSum.java](PrefixSum.java)

## Test cases and edge cases

| Case | Expected result |
| --- | --- |
| Build [6, -2, 4, 3, -1] | [0, 6, 4, 8, 11, 10] |
| Query [1, 3] | 5 |
| Query [0, 4] | 10 |
| Query [4, 4] | -1 |
| Build [] | [0] |
| Build [2147483647, 1], query [0, 1] | 2147483648 |
| Query [2, 5] on original array | IllegalArgumentException |

## Complexity

Build time O(n), extra space O(n). Each query takes O(1) time and O(1) additional space. For q queries the total time is O(n + q).

## Run

```sh
javac PrefixSum.java
java -ea PrefixSum
```

The -ea option enables assertions. Expected output:

```text
5
All 7 tests passed.
```

## References

- [USACO Guide: Introduction to Prefix Sums](https://usaco.guide/silver/prefix-sums)
- [Oracle Java Language Specification: Arrays](https://docs.oracle.com/javase/specs/jls/se17/html/jls-10.html)
