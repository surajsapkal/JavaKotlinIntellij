package sde1.java;

/*
An array is monotonic if it is either entirely non-increasing or entirely non-decreasing.

Given an integer array nums, return true if the array is monotonic, otherwise return false.

Input: nums = [1, 2, 2, 3]
Output: true
The array is non-decreasing.

Input: nums = [6, 5, 4, 4]
Output: true
The array is non-increasing.

Input: nums = [1, 3, 2]
Output: false
The array is neither.

Input: nums = [5, 5, 5, 5]
Output: true
Equal elements are allowed.
*/

public class MonotonicArray {

    public static void main(String[] args){

        //int[] nums = {1, 2, 2, 1};
        int[] nums = {1, 2, 3, 4, 5, 2};
        System.out.println("Is Monotonic: " + isMonotonic(nums));

    }

    private static boolean isMonotonic(int[] nums){

        boolean dec = true;
        boolean inc = true;

        for (int i = 0; i <= nums.length-2; i++){
            if (nums[i] < nums[i+1]) dec = false;

            if (nums[i] > nums[i+1]) inc = false;
        }

        return inc;

    }

}
