package org.dsaSeries.java60days.day2;

import java.util.*;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str="Swiss";
        str=str.toLowerCase();

        //simpler approach
//        for(char i:str.toCharArray()){
//            if(str.indexOf(i)==str.lastIndexOf(i)){
//                System.out.println(i);
//                break;
//            }
//        }
        //using map
        Map<Character,Integer> map=new LinkedHashMap<>();
        for(char i:str.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(char i:str.toCharArray()){
            if(map.get(i)==1){
                System.out.println(i);
                break;
            }
        }

        //Time Complexity is n square
//        int len=str.length();
//        Set<Character> charSet=new LinkedHashSet<>();
//        for(int i=0;i<len;i++){
//            String subStr=str.substring(i+1);
//            if(subStr.indexOf(str.charAt(i))==-1 && !charSet.contains(str.charAt(i))){
//                System.out.println(str.charAt(i));
//                break;
//            }else{
//                charSet.add(str.charAt(i));
//            }
//        }

    }
}
