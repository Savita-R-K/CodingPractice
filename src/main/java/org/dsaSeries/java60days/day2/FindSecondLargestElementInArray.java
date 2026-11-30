package org.dsaSeries.java60days.day2;

import java.util.TreeSet;

public class FindSecondLargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 30};
        TreeSet<Integer> set=new TreeSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set.lower(set.last()));
//        System.out.println(set.first());
    }
}
