package org.dsaSeries.java60days.day2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class FrequencyOfEachCharacterInAString {
    public static void main(String[] args) {
        String str= "Automation".toLowerCase();
        Map<Character,Integer> map=new LinkedHashMap<>();
        for(char i:str.toCharArray()){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        Set<Map.Entry<Character,Integer>> entrySet=map.entrySet();
        for(Map.Entry<Character,Integer> entry:entrySet){
            System.out.println(entry.getKey()+"="+entry.getValue());
        }
    }
}
