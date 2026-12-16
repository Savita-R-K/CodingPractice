package org.dsaSeries.java60days.day2;

import java.util.TreeSet;

public class FindSecondLargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10, 25, 5, 40, 30, 25, 30, 40};
        //Using loop
        int max=arr[0];
        //works for negative array elements too
        int max2=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max2=max;
                max=arr[i];
            }else if(arr[i]!=max && max2<arr[i]){
                max2=arr[i];
            }
        }
        System.out.println(max2);

        //Using Tree Set
        TreeSet<Integer> set=new TreeSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set.lower(set.last()));
//        System.out.println(set.first());


    }
}
