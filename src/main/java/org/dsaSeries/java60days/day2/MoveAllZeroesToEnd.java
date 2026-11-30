package org.dsaSeries.java60days.day2;

import java.util.Arrays;
import java.util.stream.Stream;

public class MoveAllZeroesToEnd {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int i=0,j=0;
        while(i<arr.length){
            if(arr[i]==0){
                i++;
            }else{
                arr[j]=arr[i];
                j++;
                i++;
            }
        }
        for(int k=j;k<arr.length;k++){
            arr[k]=0;
        }
//        Stream.of(arr).forEach(System.out::println);
        for(int ele:arr){
            System.out.println(ele);
        }
    }
}
