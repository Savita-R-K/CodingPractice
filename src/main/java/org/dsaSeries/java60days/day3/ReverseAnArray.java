package org.dsaSeries.java60days.day3;

import java.util.Arrays;
import java.util.stream.Stream;

public class ReverseAnArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 8, 10,15};
        int[] revArr=new int[arr.length];
        for(int i= arr.length-1,j=0;i>=0;i--,j++){
            revArr[j]=arr[i];
        }
        Arrays.stream(revArr).forEach(System.out::println);
    }
}
