package Leetcode;

import java.util.Arrays;

public class Product_Of_Array_Except_Self {

    public static int[] productExceptSelf(int[] nums) {
        int prod = 1;
        int zero = 0;
        int idx = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                idx = i;
                zero++;
                continue;
            }
            prod *= nums[i];
        }
        int ans[] = new int[nums.length];
        Arrays.fill(ans, 0);
        if (zero > 1) {
            return ans; 
        }else if (zero == 1) {
            ans[idx] = prod;
            return ans;
        }
        for (int i = 0; i < nums.length; i++) {
            ans[i] = prod / nums[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {-1, 1, 0, -3, 3};
        int arr[] = productExceptSelf(nums);
        System.out.println(Arrays.toString(arr));
    }
}
