package org.dsaSeries.java60days.day3;

import java.util.*;

public class FirstRepeatingNumInArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 0, 2, 5, 4, 7};
        //using array list
        List<Integer> arrayList=new ArrayList<>();
        for(int i : arr){
            if(!arrayList.contains(i)){
                arrayList.add(i);
            }else{
                System.out.println("First repeating number using arraylist : "+i);
                break;
            }
        }
        //using set
        Set<Integer> set=new HashSet<>();
        for(int i : arr){
            if(!set.add(i)){
                System.out.println("First repeating number using set : "+i);
                break;
            }
        }

        //First repeating number 1
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:arr){  //arr keeps the order
            map.put(i,map.getOrDefault(i,0)+1);
            if(map.get(i)==2){
                System.out.println("The first repeating number is using map : "+i);
                System.exit(0);
            }
        }
        System.out.println("No repeating number");
    }
}
