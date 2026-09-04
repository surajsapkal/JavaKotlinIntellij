package sde1.java;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FirstNonRepeatingChar {

    /*public static void main(String[] args){

        String string = "aabbcdde";
        System.out.println("Non Repeating Char: " + nonRepeatingChar(string));

    }

    private static char nonRepeatingChar(String string){

        HashMap<Character, Integer> hashMap = new HashMap<>();

        char[] chaArr = string.toCharArray();

        for (char c : chaArr){
            hashMap.put(c,hashMap.getOrDefault(c,0) + 1);
        }

        for (char c : chaArr){
            if (hashMap.get(c) == 1){
                return c;
            }
        }

        return '_';

    }*/

    public static void main(String[] args){

        String string = "aabbcdde";
        System.out.println("Non Repeating First Char " + nonRepeatingFirstChar(string));

        System.out.println("Non Repeating First Char " + allNonRepeatingChar(string));

    }

    private static char nonRepeatingFirstChar(String string){

        HashMap<Character,Integer> hashMap = new HashMap<>();

        char[] charArr = string.toCharArray();
        for (char c : charArr){
            hashMap.put(c,hashMap.getOrDefault(c,0) + 1);
        }

        for (char c : charArr){
            if (hashMap.get(c) == 1){
                return c;
            }
        }

        return '-';

    }

    private static List<Character> allNonRepeatingChar(String string){
        HashMap<Character,Integer> hashMap = new HashMap<>();
        List<Character> repChar = new ArrayList<>();

        char[] charArr = string.toCharArray();
        for (char c : charArr){
            hashMap.put(c,hashMap.getOrDefault(c,0) + 1);
        }

        for (char c : charArr){
            if (hashMap.get(c) == 1){
                repChar.add(c);
            }
        }
        return repChar;
    }

}
