package sde1.java;

public class MissingNumber {

    public static void main(String[] args){

        int[] nums = {1, 2, 3, 4, 6};
        System.out.println("Missing Number: " + missingNumber(nums));

    }

    private static int missingNumber(int[] nums){

        int n = nums.length+1;
        int expectedSum = n * (n + 1)/2;
        int actualSum = 0;

        for (int num: nums){
            actualSum += num;
        }

        return expectedSum - actualSum;

    }

}
