class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = 0, right = nums.length;
        // 1. Find the first index where nums[i] >= target
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int start = left;

        // If target isn't in the array, return [-1, -1]
        if (start == nums.length || nums[start] != target) {
            return new int[]{-1, -1};
        }

        // 2. Find the first index where nums[i] > target
        left = 0;
        right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int end = left - 1;

        return new int[]{start, end};
    }
}
