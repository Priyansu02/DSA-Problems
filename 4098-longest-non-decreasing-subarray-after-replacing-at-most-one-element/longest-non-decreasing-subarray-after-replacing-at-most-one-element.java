
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate non-decreasing lengths from left
        left[0] = 1;

        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Calculate non-decreasing lengths from right
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        // Try replacing every index
        for (int i = 0; i < n; i++) {

            int l = 0;
            int r = 0;

            if (i > 0) {
                l = left[i - 1];
            }

            if (i < n - 1) {
                r = right[i + 1];
            }

            // Connect only left or only right
            ans = Math.max(ans, l + 1);
            ans = Math.max(ans, r + 1);

            // Connect both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, l + 1 + r);
            }
        }

        return Math.min(ans, n);
    }
}
