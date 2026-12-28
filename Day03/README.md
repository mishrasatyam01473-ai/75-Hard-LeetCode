# Day 03 — Rotate Array

- **Problem:** [189. Rotate Array](https://leetcode.com/problems/rotate-array/)
- **Difficulty:** Medium
- **Language:** Java

## Approach
1. Normalize `k` using `k = k % n` so rotations greater than the array length `n` wrap around properly.
2. Create an auxiliary array `rotated` of size `n` and place each element `nums[i]` at its target index `(i + k) % n`.
3. Copy all elements from `rotated` back into `nums`.

*(Note: This can also be solved in `O(1)` extra space using the three-step in-place array reversal method.)*

## Complexity
- **Time Complexity:** `O(n)` — two linear passes through the array.
- **Space Complexity:** `O(n)` — auxiliary array `rotated` of size `n`.

## Files
- [Solution.java](./Solution.java)
- ![Submission Screenshot](./Screenshot%202026-12-28%20080040.jpg)
