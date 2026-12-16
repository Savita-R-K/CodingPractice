package org.dsaSeries.java60days.day1;

public class CountVowelsInString {
    public static void main(String[] args) {
        //approach 1
        String str = "Hello, Welcome to Java 8 Programming 500!";
        String vowels = "aeiou";
        int vowel_count = 0;
        int consonant_count = 0;
        int digits_count = 0;
        int spaces_count=0;

        str = str.toLowerCase();
        for (char i : str.toCharArray()) {
            if(i==' ') {
                spaces_count++;
            }else if(Character.isLetter(i)){
                    if(vowels.indexOf(i) != -1) {
                        vowel_count++;
                    }else{
                        consonant_count++;
                    }
            }else if(Character.isDigit(i)){
                    digits_count++;
            }
        }
        System.out.println("spaces_count : "+spaces_count);
        System.out.println("vowel_count : "+vowel_count);
        System.out.println("consonant_count : "+consonant_count);
        System.out.println("digits_count : "+digits_count);

        //approach 2 :regex
        //Replace all non-vowel characters to empty string and remaining are vowels
        int vowelCount=str.replaceAll("(?i)[^aeiou]","").length();
        System.out.println("count using regex : "+ vowelCount);
    }
}
