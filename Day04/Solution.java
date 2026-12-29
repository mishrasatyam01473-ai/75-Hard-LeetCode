// LeetCode 53. Maximum Subarray (Medium)
// Pattern: Kadane's Algorithm
// Time Complexity: O(n) | Space Complexity: O(1)

class Solution {
    public int maxSubArray(int[] nums) {
        int result = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            result += nums[i];
            max = Math.max(result, max);
            if (result < 0) {
                result = 0;
            }
        }
        return max;
    }
}
