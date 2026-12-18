package org.dsaSeries.java60days.day3;

import java.util.LinkedHashMap;
import java.util.Map;

public class FrequencyOfEachEleInArray {
    public static void main(String[] args) {
            int[] arr={1,2,3,3,4,2,5,6};
            Map<Integer,Integer> map=new LinkedHashMap<>();
            for(int i:arr){
                map.put(i,map.getOrDefault(i,0)+1);
            }
            for(Map.Entry<Integer,Integer> entry:map.entrySet()){
                System.out.println(entry.getKey()+" "+entry.getValue());
            }
    }
}
