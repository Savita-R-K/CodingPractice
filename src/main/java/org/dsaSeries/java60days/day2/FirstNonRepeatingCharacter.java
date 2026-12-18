package org.dsaSeries.java60days.day2;

import java.util.*;

public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        String str="Swiss";
        str=str.toLowerCase();

//        simpler approach
        for(char i:str.toCharArray()){
            if(str.indexOf(i)==str.lastIndexOf(i)){
                System.out.println(i);
                break;
            }
        }
        //using map
//        Map<Character,Integer> map=new LinkedHashMap<>();
//        for(char i:str.toCharArray()){
//            map.put(i,map.getOrDefault(i,0)+1);
//        }
//        for(char i:str.toCharArray()){
//            if(map.get(i)==1){
//                System.out.println(i);
//                break;
//            }
//        }

    }
}
