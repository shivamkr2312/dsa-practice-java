# 002. Reverse an Array

Difficulty: Easy

## Problem

Reverse an integer array in place without creating a second array.

## Approach

Use two pointers, one at the first element and one at the last. Swap those elements, move both pointers toward the center, and stop when they meet or cross.

## Dry run

- Start [1,2,3,4,5]; swap index 0 & 4 → [5,2,3,4,1]; swap index 1 & 3 → [5,4,3,2,1].

## Code

[ReverseArray.java](ReverseArray.java)

## Test cases and edge cases

[1,2,3,4,5] → [5,4,3,2,1]; [1,2] → [2,1]; [7] unchanged; [] unchanged.

## Complexity

Time O(n), space O(1).

## Run

```sh
javac ReverseArray.java
java -ea ReverseArray
```

The `-ea` option enables the assertions in the main method.
