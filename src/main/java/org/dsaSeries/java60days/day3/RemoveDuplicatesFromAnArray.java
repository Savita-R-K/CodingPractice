package org.dsaSeries.java60days.day3;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromAnArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,2,5,6};
        Set<Integer> set=new LinkedHashSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set);
    }
}
