# 001. Minimum and Maximum in an Array

Difficulty: Easy

## Problem

Given a non-empty integer array, find its minimum and maximum values in one traversal.

## Approach

Initialize both min and max to the first element. Scan the rest of the array; update min when a smaller value is found, and max when a larger value is found.

## Dry run

- a = [4, -3, 8, 2].
- Start min=4, max=4; read -3 → min=-3; read 8 → max=8; read 2 → no change.
- Result: [-3, 8].

## Code

[MinMax.java](MinMax.java)

## Test cases and edge cases

[4,-3,8,2] → [-3,8]; [7] → [7,7]; [-8,-2,-5] → [-8,-2]; empty array → invalid input.

## Complexity

Time O(n), space O(1) auxiliary.

## Run

```sh
javac MinMax.java
java -ea MinMax
```

The `-ea` option enables the assertions in the main method.
