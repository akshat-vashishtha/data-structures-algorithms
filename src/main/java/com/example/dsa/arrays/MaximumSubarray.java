package com.example.dsa.arrays;

/**
 * Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
 * Output: 6
 * Explanation: The subarray [4,-1,2,1] has the largest sum 6.
 */
public class MaximumSubarray {
    public static void main(String[] args) {
        MaximumSubarray obj = new MaximumSubarray();
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int maxValue = obj.maxSubArray(nums);
        System.out.println(maxValue);
    }

    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int index = 1; index < nums.length; index++) {
            if (currentSum<0) {
                currentSum = 0;
            }
            currentSum = currentSum + nums[index];
            if (maxSum < currentSum) {
                maxSum = currentSum;
            }
        }
        return maxSum;
    }
}
