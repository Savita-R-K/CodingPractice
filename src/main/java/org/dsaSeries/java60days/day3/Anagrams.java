package org.dsaSeries.java60days.day3;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Anagrams {
    public static void main(String[] args) {
        String str1 = "Astronomer".toLowerCase();
        String str2 = "Moon Starer".toLowerCase();
        Map<Character, Integer> map1 = new HashMap<>();
        for (char i : str1.toCharArray()) {
            if (Character.isLetterOrDigit(i)) {
                map1.put(i, map1.getOrDefault(i, 0) + 1);
            }
        }
        for (char i : str2.toCharArray()) {
            if (Character.isLetterOrDigit(i)) {
                map1.put(i, map1.getOrDefault(i, 0) - 1);
            }
        }
        //equals method does not compare the order of map, instead it just checks if all the key and value pair are same in both
        for (Map.Entry<Character, Integer> entry : map1.entrySet()) {
            if (entry.getValue() != 0) {
                System.out.println("The two strings are not Anagrams");
                System.exit(0);
            }
        }
        System.out.println("The two strings are Anagrams");

    }


//    public static void main(String[] args) {
//        String str1 = "Astronomer123".toLowerCase();
//        String str2 = "Moon Starer123".toLowerCase();
//
//        System.out.println(isAnagram(str1, str2)
//                ? "The two strings are Anagrams"
//                : "The two strings are not Anagrams");
//    }
//    static boolean isAnagram(String a, String b) {
//        int[] count = new int[128];// ASCII: covers letters and digits(0-127 characters)
//        //Only single array
//        // where one loop count the each char
//        //other loop decreases the count
//        //so if both have same no.of each character than the each count[char] should be zero at the end of second loop
//        for (char c : a.toLowerCase().toCharArray()) {
//            if (Character.isLetterOrDigit(c)) count[c]++;
//        }
//        for (char c : b.toLowerCase().toCharArray()) {
//            if (Character.isLetterOrDigit(c)) count[c]--;
//        }
//
//        for (int n : count) {
//            if (n != 0) return false;
//        }
//        return true;
//    }
}

