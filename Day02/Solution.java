package Day02;
// LeetCode 977. Squares of a Sorted Array (Easy)

// Pattern: Square & Sort
// Time Complexity: O(n log n) | Space Complexity: O(log n)

import java.util.Arrays;

class Solution {
    public int[] sortedSquares(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            nums[i] = nums[i] * nums[i];
        }
        Arrays.sort(nums);
        return nums;
    }
}
