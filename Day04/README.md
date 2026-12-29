# Day 04 — Maximum Subarray

- **Problem:** [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)
- **Difficulty:** Medium
- **Language:** Java

## Approach
Use **Kadane's Algorithm** to find the contiguous subarray with the largest sum in a single pass:
1. Maintain a running sum `result` initialized to `0` and `max` initialized to `Integer.MIN_VALUE`.
2. For each element `nums[i]`, add it to `result` and update `max = Math.max(result, max)`.
3. If `result` drops below `0`, reset `result = 0` since a negative prefix sum will only decrease any future subarray sum.

## Complexity
- **Time Complexity:** `O(n)` — single linear pass through `nums`.
- **Space Complexity:** `O(1)` — constant extra space.

## Files
- [Solution.java](./Solution.java)
- ![Accepted Submission](./Screenshot%202026-12-29%20071510.jpg)
