# Day 07 — Majority Element II

- **Problem:** [229. Majority Element II](https://leetcode.com/problems/majority-element-ii/)
- **Difficulty:** Medium
- **Language:** Java

## Approach
Use a `HashMap<Integer, Integer>` to count the frequency of each element in `nums`:
1. Iterate through `nums` and store/increment each number's count in `map`.
2. Iterate over `map.entrySet()` and collect every key whose count is strictly greater than `nums.length / 3` into `maxm`.
3. Return `maxm`.

*(Note: This can also be solved in `O(1)` space using the extended Boyer–Moore Voting Algorithm with two candidates.)*

## Complexity
- **Time Complexity:** `O(n)` — single pass to count frequencies plus a linear scan over the map entries.
- **Space Complexity:** `O(n)` — HashMap storing up to `n` distinct elements.

## Files
- [Solution.java](./Solution.java)
- ![Accepted Submission](./Screenshot%202027-01-01%20192941.jpg)
