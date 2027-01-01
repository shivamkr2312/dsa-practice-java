# 016. Insertion Sort

**Difficulty:** Easy

## Problem
Given a non-null integer array, rearrange its elements from smallest to largest in place. Implement insertion sort rather than calling a built-in sorting method. The array may be empty or contain duplicate and negative values.

**Example:** [6, 3, 4, 1] -> [1, 3, 4, 6]

## Approach
Imagine organizing cards in your hand. The prefix before i is sorted. Save a[i] as key, shift larger values in the prefix one position to the right, and place key into the resulting gap.

1. Begin at index 1 (a single element is already sorted).
2. Store a[i] in key so shifting cannot lose it.
3. Move backward through the prefix while a[j] > key, shifting each larger value right.
4. Write key at j+1, even if no shift was necessary.

Use a strict greater-than comparison: equal values are not shifted past one another.

## Dry run
| Step | Key and action | Array after pass |
| --- | --- | --- |
| Start | - | [6, 3, 4, 1] |
| i = 1 | 3, shift 6 | [3, 6, 4, 1] |
| i = 2 | 4, shift 6 | [3, 4, 6, 1] |
| i = 3 | 1, shift 6, 4, 3 | [1, 3, 4, 6] |

Every completed pass preserves an ascending prefix.

## Complexity
- Best time: O(n) for already sorted input, because each pass checks the preceding element and stops.
- Average and worst time: O(n^2), with maximum shifts on a descending array.
- Extra space: O(1). The method modifies the input array.
- Stable with the strict greater-than condition.

## Tests
| Input | Expected |
| --- | --- |
| [6, 3, 4, 1] | [1, 3, 4, 6] |
| [] | [] |
| [9] | [9] |
| [1, 2, 3] | [1, 2, 3] |
| [4, 3, 2, 1] | [1, 2, 3, 4] |
| [5, 5, 5] | [5, 5, 5] |
| [0, -3, 5, -3] | [-3, -3, 0, 5] |
| [MAX_INT, MIN_INT] | [MIN_INT, MAX_INT] |

## Run
`javac InsertionSort.java` then `java -ea InsertionSort`. The assertions compare the actual sorted array to its expected content. `-ea` enables them.

## Compare approaches
Insertion sort can take linear time on sorted input, while selection sort scans the entire remaining suffix every pass. Both are valuable for learning in-place sorting; larger inputs usually benefit from O(n log n) algorithms or the standard library.

References: [Princeton elementary sorts](https://algs4.cs.princeton.edu/21elementary/), [Java Arrays API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html).
