# 015. Selection Sort

**Difficulty:** Easy

## Problem
Given a non-null integer array, rearrange its elements from smallest to largest in place. Implement selection sort rather than using a built-in sorting method. Duplicates and negative values are allowed; an empty array stays empty.

**Example:** [7, 2, 5, 2] -> [2, 2, 5, 7]

## Approach
The prefix before index i is already sorted and contains the smallest i entries. Find the index of the minimum value in the remaining suffix, then swap that entry into position i. Continue until only one element remains.

1. Start at i = 0.
2. Scan the rest of the array for the smallest value, retaining its index.
3. Swap it into a[i] if needed.
4. Move i forward; the sorted prefix grows by one.

## Dry run
| Step | Minimum found | Array after pass |
| --- | --- | --- |
| Start | - | [7, 2, 5, 2] |
| i = 0 | 2 at index 1 | [2, 7, 5, 2] |
| i = 1 | 2 at index 3 | [2, 2, 5, 7] |
| i = 2 | 5 at index 2 | [2, 2, 5, 7] |

The prefix is final after each pass.

## Complexity
- Best, average, worst time: O(n^2). Each pass scans the remaining suffix regardless of original order (n(n-1)/2 comparisons).
- Extra space: O(1). Sorting is in place.
- At most n-1 swaps. Basic swap-based selection sort is not stable: equal items may change relative order.

## Tests
| Input | Expected |
| --- | --- |
| [7, 2, 5, 2] | [2, 2, 5, 7] |
| [] | [] |
| [9] | [9] |
| [1, 2, 3] | [1, 2, 3] |
| [4, 3, 2, 1] | [1, 2, 3, 4] |
| [5, 5, 5] | [5, 5, 5] |
| [0, -3, 5] | [-3, 0, 5] |
| [MAX_INT, MIN_INT] | [MIN_INT, MAX_INT] |

## Run
`javac SelectionSort.java` then `java -ea SelectionSort`. The assertions compare the actual sorted array to its expected content. `-ea` enables them.

## Compare approaches
Selection sort is simple and swaps relatively few times. Insertion sort is adaptive and typically preferable for nearly sorted input. For production Java, prefer the standard library when an interview does not require implementing the algorithm.

References: [Princeton elementary sorts](https://algs4.cs.princeton.edu/21elementary/), [Java Arrays API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html).
