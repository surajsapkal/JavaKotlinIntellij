package sde1.java;

public class SecondLargestNumber {

    public static void main(String[] args){

        int[] nums = {10, 20, 30, 40, 50};

        System.out.println("Second Largest Number: " + secLargNum(nums));
        
        System.out.println("Second Largest Number: " + secondLargestNum(nums));

    }

    // time complexity O(2*n)
    // space complexity O(1)
    private static int secLargNum(int[] nums){

        int largest = 0;
        int secLarg = 0;
        
        for (int num : nums){
            if (num > largest){
                largest = num;
            }
        }

        for (int n : nums){
            if (n > secLarg && n != largest){
                secLarg = n;
            }
        }

        return secLarg;
    }

    // time complexity O(n)
    // space complexity O(1)
    private static int secondLargestNum(int[] nums){
        
        int largest = 0;
        int secLarg = 0;
        
        for (int n: nums){
            
            if (n > largest){
                secLarg = largest;
                largest = n;
            } else if (n < largest && n >= secLarg) {
                secLarg = n;
            }
        }

        return secLarg;
        
    }

}
