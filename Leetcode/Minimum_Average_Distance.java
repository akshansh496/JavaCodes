package Leetcode;

public class Minimum_Average_Distance {

    public static int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long min = Long.MAX_VALUE;
        long prefixSum[] = new long[n];
        prefixSum[0] = nums[0];
        long suffixSum[] = new long[n];
        suffixSum[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        for (int i = n - 2; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + nums[i];
        }
        int ans = -1;
        for (int i = 0; i < n; i++) {
            long left = prefixSum[i] / (i + 1);
            long right = 0;
            if (i + 1 < n) {
                right = suffixSum[i + 1] / (n - i - 1);
            }
            if (Math.abs(left - right) < min) {
                min = Math.abs(left - right);
                ans = i;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {2, 5, 3, 9, 5, 3};
        System.out.println(minimumAverageDifference(nums));
    }
}
