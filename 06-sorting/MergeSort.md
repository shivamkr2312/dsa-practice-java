# 017. Merge Sort

**Difficulty:** Medium

## Problem
Given a non-null integer array, sort it in ascending order using merge sort, not a library sorting method. Empty arrays and duplicate or negative values are valid.

**Example:** [5, 2, 4, 1] -> [1, 2, 4, 5]

## Approach
1. Stop if the current range has zero or one element.
2. Divide it into two halves and recursively sort each half.
3. Merge both sorted halves using two pointers. Place the smaller candidate into a reusable temporary array; on ties take from the left.
4. Copy the merged range back into the original array.

## Dry run
| Stage | Values |
| --- | --- |
| Split | [5, 2] and [4, 1] |
| Recurse | [5], [2], [4], [1] |
| Merge halves | [2, 5], [1, 4] |
| Merge candidates | 1, 2, 4, 5 |
| Result | [1, 2, 4, 5] |

Since the halves are sorted before merging, their first unmerged elements are the only candidates for the next smallest value. Taking the left value on a tie preserves the original order of equal keys.

## Complexity
- Time: O(n log n) in best, average and worst cases (each level copies and merges all n elements).
- Auxiliary space: O(n) temporary array plus O(log n) recursion stack; O(n) overall.
- Stable: Yes. Not in-place in the auxiliary-space sense.

## Test cases
| Input | Expected |
| --- | --- |
| [5, 2, 4, 1] | [1, 2, 4, 5] |
| [] | [] |
| [9] | [9] |
| [1, 2, 3] | [1, 2, 3] |
| [4, 3, 2, 1] | [1, 2, 3, 4] |
| [5, 5, 5] | [5, 5, 5] |
| [0, -3, 5, -3] | [-3, -3, 0, 5] |
| [MAX_VALUE, 0, MIN_VALUE] | [MIN_VALUE, 0, MAX_VALUE] |

Run `javac MergeSort.java` then `java -ea MergeSort` (or `java -ea MergeSort.java` on Java 11+). The -ea option enables assertions, each of which verifies one expected array. 

## Further reading
- [Princeton Algorithms: Mergesort](https://algs4.cs.princeton.edu/22mergesort/)
- [Princeton Algorithms: Sorting Applications](https://algs4.cs.princeton.edu/25applications/)
