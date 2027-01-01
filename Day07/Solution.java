// LeetCode 229. Majority Element II (Medium)
// Pattern: HashMap Frequency Count
// Time Complexity: O(n) | Space Complexity: O(n)

import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }
        List<Integer> maxm = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int value = entry.getValue();
            if (value > nums.length / 3) {
                maxm.add(key);
            }
        }
        return maxm;
    }
}
