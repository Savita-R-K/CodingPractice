package org.dsaSeries.java60days.day1;

public class CountVowelsInString {
    public static void main(String[] args) {
        //approach 1
        String str = "Hello, Welcome to Java Programming";
        String vowels = "aeiou";
        int count = 0;
        str = str.toLowerCase();
        for (char i : str.toCharArray()) {
            if (vowels.indexOf(i) != -1) {
                count++;
            }
        }
        System.out.println(count);

        //approach 2 :regex
        //Replace all non-vowel characters to empty string and remaining are vowels
        int vowelCount=str.replaceAll("(?i)[^aeiou]","").length();
        System.out.println("count using regex : "+ vowelCount);
    }
}
