# Day 02 — Squares of a Sorted Array

- **Problem:** [977. Squares of a Sorted Array](https://leetcode.com/problems/squares-of-a-sorted-array/)
- **Difficulty:** Easy
- **Language:** Java

## Approach
1. Iterate through `nums` and square each element in-place (`nums[i] = nums[i] * nums[i]`).
2. Sort the resulting array using `Arrays.sort(nums)`.
3. Return `nums`.

*(Note: This can also be solved in `O(n)` time using a Two-Pointer approach from both ends of the sorted array.)*

## Complexity
- **Time Complexity:** `O(n log n)` — dominated by `Arrays.sort(nums)`.
- **Space Complexity:** `O(log n)` — auxiliary stack space used by Java's Dual-Pivot Quicksort for primitive arrays.

## Files
- [Solution.java](./Solution.java)
- ![Accepted Submission](./Screenshot%202026-12-27%20104606.jpg)
