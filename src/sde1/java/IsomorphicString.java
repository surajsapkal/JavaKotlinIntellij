package sde1.java;

import java.util.HashMap;

public class IsomorphicString {

    public static void main(String[] args){

        String s1 = "abb";
        String s2 = "hkj";

        System.out.println("Is Isomorphic: " + isIsomorphicString(s1, s2));

    }

    private static Boolean isIsomorphicString(String s1, String s2){

        if (s1.length() != s2.length()) return false;

        for (int i = 0; i < s1.length()-1; i++){

            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            HashMap<Character,Character> h1 = new HashMap<>();
            HashMap<Character,Character> h2 = new HashMap<>();

            if (h1.containsKey(c1) && h1.get(c1) != c2) return false;
            if (h2.containsKey(c2) && h2.get(c2) != c1) return false;

            h1.put(c1,c2);
            h2.put(c2,c1);

        }

        return true;

    }

}
