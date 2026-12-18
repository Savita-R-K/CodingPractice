package org.dsaSeries.java60days.day3;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingNumInArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 4, 5};
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(int i:arr){//arr keeps the order no need of LinkedHashMap
            if(map.get(i)==1){
                System.out.println(i);
                break;
            }
        }
    }
}
