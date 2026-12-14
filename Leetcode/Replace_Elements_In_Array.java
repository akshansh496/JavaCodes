package Leetcode;

import java.util.*;

public class Replace_Elements_In_Array {

    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        HashMap<Integer, Integer> reverseMap = new HashMap<>();
        for (int i = 0; i < operations.length; i++) {
            int temp = operations[i][0];
            if (reverseMap.containsKey(temp)) {
                temp = reverseMap.get(temp);
            }
            map.put(temp, operations[i][1]);
            reverseMap.put(operations[i][1], temp);
        }
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                nums[i] = map.get(nums[i]);
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 4, 6};
        int operations[][] = {{1, 3}, {4, 7}, {6, 1}};
        nums = arrayChange(nums, operations);
        System.out.println(Arrays.toString(nums));
    }
}
