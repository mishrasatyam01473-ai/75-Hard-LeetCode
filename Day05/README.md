# Day 05 — Maximum Product Subarray

- **Problem:** [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/)
- **Difficulty:** Medium
- **Language:** Java

## Approach
Because multiplying by a negative number flips the sign (turning a minimum product into a maximum product and vice versa), track both the maximum and minimum product ending at the current index:
1. Initialize `maxEnd`, `minEnd`, and `ans` to `nums[0]`.
2. For each element `nums[i]` from index `1` to `nums.length - 1`, compute three candidates:
   - `v1 = nums[i]` (start a new subarray)
   - `v2 = maxEnd * nums[i]`
   - `v3 = minEnd * nums[i]`
3. Update `maxEnd = Math.max(v1, Math.max(v2, v3))` and `minEnd = Math.min(v1, Math.min(v2, v3))`.
4. Update `ans = Math.max(ans, maxEnd)` and return `ans`.

## Complexity
- **Time Complexity:** `O(n)` — single linear pass through `nums`.
- **Space Complexity:** `O(1)` — constant extra space.

## Files
- [Solution.java](./Solution.java)
- ![Submission Screenshot](./Screenshot%202026-12-30%20112337.jpg)
