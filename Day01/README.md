# Day 01 — Two Sum

- **Problem:** [1. Two Sum](https://leetcode.com/problems/two-sum/)
- **Difficulty:** Easy
- **Language:** Java

## Approach
Use a `HashMap` to store each number and its index as we iterate through the array. For each element `nums[i]`, compute `complement = target - nums[i]`:
- If `complement` already exists in the map, return `[map.get(complement), i]`.
- Otherwise, store `(nums[i], i)` in the map and continue.

## Complexity
- **Time Complexity:** `O(n)` — single pass through the array with `O(1)` average HashMap lookups.
- **Space Complexity:** `O(n)` — in the worst case, all elements are stored in the HashMap.

## Files
- [Solution.java](./Solution.java)
- ![Accepted Submission](./Screenshot%202026-12-26%20135201.jpg)
