package org.dsaSeries.java60days.day2;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateCharactersInString {
    public static void main(String[] args) {
        String str="Seleniumlnu";
        char[] charArray=str.toCharArray();
        Set<Character> firstChar=new LinkedHashSet<>();
        Set<Character> nextChar=new LinkedHashSet<>();
        for(char i :charArray){
            if(!firstChar.add(i)){
                nextChar.add(i);
            }
        }
        for(Character i: nextChar){
            System.out.println(i);
        }

    }
}
