package sde1.java;

public class PalindromeString {

    public static void main(String[] args){

        String s1 = "level";
        String s2 = "suraj";

        System.out.println("is Palindrome: " + palindromeString(s1));
        System.out.println("is Palindrome: " + palindromeString(s2));

        System.out.println("is Palindrome Recursive: " + palindromeRecursive(s1,0,s1.length()-1));
        System.out.println("is Palindrome Recursive: " + palindromeRecursive(s2,0,s2.length()-1));

    }

    private static Boolean palindromeString(String s){

        String string = s.toLowerCase();

        int left = 0;
        int right = string.length()-1;

        while (left < right){

            if (string.charAt(left) != string.charAt(right)) return false;

            left++;
            right--;

        }

        return true;
    }

    private static Boolean palindromeRecursive(String string,int i, int j){

        if (i >= j) return true;

        if (string.charAt(i) != string.charAt(j)) return false;

        return palindromeRecursive(string, i+1, j-1);

    }

}
