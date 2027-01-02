# 018. Quick Sort with Three-Way Partitioning

**Difficulty:** Medium

## Problem
Given a non-null integer array, sort it in ascending order using quicksort, not a library sorting method. Handle duplicate values without repeatedly sorting the region equal to the pivot.

**Example:** [4, 2, 3, 2, 1] -> [1, 2, 2, 3, 4]

## Approach
1. Stop if the range has zero or one element. Choose its middle element's value as the pivot.
2. Keep three pointers: left (next position for smaller values), scan (next unexplored value), and right (next position for larger values).
3. If the scanned value is smaller, swap with left and advance both. If larger, swap with right and move right backward without advancing scan, as the incoming value is unexamined. If equal, advance scan.
4. Recurse only on the smaller and larger regions; the equal region is already in its final position.

## Dry run
Pivot = 3 for [4, 2, 3, 2, 1].

| Action | Array | left / scan / right |
| --- | --- | --- |
| Start | [4, 2, 3, 2, 1] | 0 / 0 / 4 |
| 4 > 3, swap with right | [1, 2, 3, 2, 4] | 0 / 0 / 3 |
| 1 < 3, move left | [1, 2, 3, 2, 4] | 1 / 1 / 3 |
| 2 < 3, move left | [1, 2, 3, 2, 4] | 2 / 2 / 3 |
| 3 = 3, advance scan | [1, 2, 3, 2, 4] | 2 / 3 / 3 |
| 2 < 3, swap with left | [1, 2, 2, 3, 4] | 3 / 4 / 3 |

Then sort [1, 2, 2] and [4] recursively.

## Complexity
- Time: O(n log n) for balanced partitions and on average over random permutations of distinct keys; worst O(n^2) for consistently unbalanced partitions. All-equal input takes O(n).
- Auxiliary space: O(log n) stack for balanced partitions; O(n) worst-case stack. The partition uses O(1) additional space.
- Stable: No. Unlike merge sort, no temporary array is required.

## Test cases
| Input | Expected |
| --- | --- |
| [4, 2, 3, 2, 1] | [1, 2, 2, 3, 4] |
| [] | [] |
| [9] | [9] |
| [1, 2, 3] | [1, 2, 3] |
| [4, 3, 2, 1] | [1, 2, 3, 4] |
| [5, 5, 5] | [5, 5, 5] |
| [0, -3, 5, -3] | [-3, -3, 0, 5] |
| [MAX_VALUE, 0, MIN_VALUE] | [MIN_VALUE, 0, MAX_VALUE] |

Run `javac QuickSort.java` then `java -ea QuickSort` (or `java -ea QuickSort.java` on Java 11+). The -ea option enables assertions, each of which verifies one expected array.

## Further reading
- [Princeton Algorithms: Quicksort](https://algs4.cs.princeton.edu/23quicksort/)
- [Princeton Algorithms: Performance comparison](https://algs4.cs.princeton.edu/cheatsheet/)
