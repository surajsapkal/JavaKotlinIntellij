package sde1.java;

import java.util.Arrays;

public class ReverseString {

    public static void main(String[] args){

        String string = "suraj";

        // brute force approach
        System.out.println("Reversed String: " + reverseString(string));

        // using inbuilt method
        System.out.println("Reversed String: " + reverseString2(string));

        // using reverse for loop
        System.out.println("Reversed String: " + reverseString3(string));

    }

    private static String reverseString(String string){

        char[] arr = string.toCharArray();

        int left = 0;
        int right= string.length()-1;

         while (left < right){
             char temp = arr[left];
             arr[left++] = arr[right];
             arr[right--] = temp;
         }

         return Arrays.toString(arr);

    }

    private static String reverseString2(String str){

        StringBuilder sb = new StringBuilder(str);

        sb.reverse();

        return str;

    }

    private static String reverseString3(String string){

        StringBuilder sb = new StringBuilder();

        for (int i = string.length() - 1;  i >= 0; i--){
            sb.append(string.charAt(i));
        }

        return sb.toString();

    }

}
