// LeetCode 169. Majority Element (Easy)
// Pattern: HashMap Frequency Count
// Time Complexity: O(n) | Space Complexity: O(n)

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> maj = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (maj.containsKey(nums[i])) {
                maj.put(nums[i], maj.getOrDefault(nums[i], 0) + 1);
            } else {
                maj.put(nums[i], 1);
            }
        }
        int max = Collections.max(maj.entrySet(), Map.Entry.comparingByValue()).getKey();
        return max;
    }
}
