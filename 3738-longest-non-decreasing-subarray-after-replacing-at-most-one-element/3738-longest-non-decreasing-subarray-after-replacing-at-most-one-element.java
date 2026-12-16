class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of the longest non-decreasing subarray ending at index i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // right[i]: length of the longest non-decreasing subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int maxLen = 1;

        // 1. Check max length without replacement or by extending ends by 1
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, left[i]);
            if (i > 0) {
                // Replace nums[i] to extend left[i - 1]
                maxLen = Math.max(maxLen, left[i - 1] + 1);
            }
            if (i < n - 1) {
                // Replace nums[i] to extend right[i + 1]
                maxLen = Math.max(maxLen, right[i + 1] + 1);
            }
        }

        // 2. Check merging left[i - 1] and right[i + 1] by replacing nums[i]
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return maxLen;
    }
}
