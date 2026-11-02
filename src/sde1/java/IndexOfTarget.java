package sde1.java;

public class IndexOfTarget {

    public static void main(String[] args){

        int[] nums = {2, 4, 5, 7, 8, 9, 11, 45, 59, 60};
        int target = 7;

        // for sorted array
        System.out.println("Index: " + indexOfTarget(nums, target));
        System.out.println("Index: " + indexOfTargetRecursive(nums, target, 0, nums.length-1));

        // for unsorted array - optimal solution
        System.out.println("Index: " + targetIndex(nums,target));

    }

    // Binary Search
    private static int indexOfTarget(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;

        while (left < right){
            int mid = left + (right - left)/2;

            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid; else right = mid;

        }

        return -1;

    }

    // Binary Search Using Recursive
    private static int indexOfTargetRecursive(int[] nums, int target, int left, int right){

        if (left > right) return -1;

        int mid = left + (right-left)/2;
        if (nums[mid] == target) return mid;

        if (nums[mid] < target) return indexOfTargetRecursive(nums, target, left + mid, right);
        return indexOfTargetRecursive(nums, target, left, right-mid);

    }

    private static int targetIndex(int[] nums, int target){

        for (int i = 0; i <= nums.length-1; i++){
            if (nums[i] == target) return i;
        }

        return -1;

    }

}
