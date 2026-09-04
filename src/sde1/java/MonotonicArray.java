package sde1.java;

public class MonotonicArray {

    public static void main(String[] args){

        int[] nums = {1, 2, 2, 3};

        System.out.println("Is Monotonic: " + isMonotonic(nums));

    }

    private static Boolean isMonotonic(int[] nums){

        boolean inc = true;
        boolean dec = true;

        for (int i = 0; i <= nums.length-2; i++){
            if (nums[i] < nums[i+1]) dec = false;
        }

        for (int i = 0; i <= nums.length-2; i++){
            if (nums[i] > nums[i+1]) inc = false;
        }

        if ( dec == true || inc == true) return true; else return false;

    }

}
