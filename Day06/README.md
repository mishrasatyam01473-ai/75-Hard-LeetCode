# Day 06 — Majority Element

- **Problem:** [169. Majority Element](https://leetcode.com/problems/majority-element/)
- **Difficulty:** Easy
- **Language:** Java

## Approach
Use a `HashMap<Integer, Integer>` to count the frequency of each element in `nums`:
1. Iterate through `nums` and store/increment each number's count in `maj`.
2. Find the entry with the maximum frequency using `Collections.max(maj.entrySet(), Map.Entry.comparingByValue())` and return its key.

*(Note: This can also be solved in `O(1)` space using the Boyer–Moore Voting Algorithm.)*

## Complexity
- **Time Complexity:** `O(n)` — single pass to count frequencies plus a linear scan over the map entries.
- **Space Complexity:** `O(n)` — HashMap storing up to `n` distinct elements.

## Files
- [Solution.java](./Solution.java)
- ![Accepted Submission](./Screenshot%202026-12-31%20091734.jpg)
