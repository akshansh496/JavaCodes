package Leetcode;

import java.util.Arrays;

public class Max_Product_Of_Three_Elements_After_One_Replacement {

    public static long maxProduct(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long temp = 100000;
        return temp * nums[n - 1] * nums[n - 2];
    }

    public static void main(String[] args) {
        int nums[] = {-4, -2, -1, -3};
        System.out.println(maxProduct(nums));
    }
}
