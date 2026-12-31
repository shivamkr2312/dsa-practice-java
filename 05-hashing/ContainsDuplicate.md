# 013. Contains Duplicate

Difficulty: Easy

## Problem

Decide whether any two positions in a non-null integer array hold equal values. Return true when a duplicate exists and false when all values are distinct. The empty array has no duplicates. Leave the original array unchanged.

Example: [6, -2, 9, 6] returns true.

## Approach

Use a HashSet to store values already encountered. A set stores unique elements; its add method returns false when the value is already present. Scan the array once. If an attempted insertion fails because the value exists, return true. If the loop finishes without a duplicate, return false.

A nested loop could compare each pair in O(n²) time. Sorting then checking neighbors costs O(n log n) and may change the array unless a copy is made. Hashing trades additional memory for expected linear time without changing the input. The set's iteration order is irrelevant.

## Dry run

Input: [6, -2, 9, 6].

| Value | Seen before | add result | Decision |
| --- | --- | --- | --- |
| 6 | {} | true | Continue |
| -2 | {6} | true | Continue |
| 9 | {6, -2} | true | Continue |
| 6 | {6, -2, 9} | false | Return true |

Set members are shown in encounter order only for explanation; HashSet does not guarantee iteration order.

## Code

[ContainsDuplicate.java](ContainsDuplicate.java)

## Test cases and edge cases

| Input | Expected |
| --- | --- |
| [6, -2, 9, 6] | true |
| [6, -2, 9, 0] | false |
| [] | false |
| [9] | false |
| [0, 0] | true |
| [-7, -7, -7] | true |
| [Integer.MIN_VALUE, Integer.MAX_VALUE] | false |
| [3, 5, Integer.MIN_VALUE, Integer.MIN_VALUE] | true |

## Complexity

Expected time O(n), assuming well-distributed hashes and amortized insertions. Auxiliary space O(n) in the worst case, when every value is distinct. Early duplicate detection may finish sooner.

## Run

```sh
javac ContainsDuplicate.java
java -ea ContainsDuplicate
```

Expected output: true, followed by "All 8 tests passed." The -ea flag enables assertions.

## References

- [LeetCode: Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)
- [Java HashSet API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/HashSet.html)
