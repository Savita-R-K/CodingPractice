package org.dsaSeries.java60days.day2;

import java.util.HashSet;
import java.util.Set;

public class FindDuplicateValuesInArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10, 50, 10, 50};
        Set<Integer> firstVal=new HashSet<>();
        Set<Integer> nextVal=new HashSet<>();
        for(int i:arr){
            if(!firstVal.add(i)){
                nextVal.add(i);
            }
        }
        for(Integer i:nextVal){
            System.out.println(i);
        }
    }
}
