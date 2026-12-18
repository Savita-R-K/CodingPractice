package org.dsaSeries.java60days.day3;

import java.util.Arrays;

public class MoveToRightByGivenNumber {
    public static void main(String[] args) {
        int pos=2;
        int[] arr = {5, 7, 1, 5, 3, 6, 4};

        //Even if length is greater than array length, modulus gives the same value as original pos
        //ex: pos = 15%7=1 (rotating 15 pos is equal to rotating 1 position)
        pos = pos % arr.length;

        rotateArray(arr,0,pos-1);
        Arrays.stream(arr).forEach(System.out::print);
        System.out.println();

        rotateArray(arr,pos, arr.length-1);
        Arrays.stream(arr).forEach(System.out::print);
        System.out.println();

        rotateArray(arr,0,arr.length-1);
        Arrays.stream(arr).forEach(System.out::print);

        //extra memory consumption
//        int[] arr2=new int[arr.length];
//        for(int i=arr.length-pos,j=0;i<arr.length;i++,j++){
//            arr2[j]=arr[i];
//        }
//        for(int i=0,j=pos;i<arr.length-pos;i++,j++){
//            arr2[j]=arr[i];
//        }
//        Arrays.stream(arr2).forEach(System.out::println);
    }

    public static void rotateArray(int []arr,int start,int end){
        int temp;
        for(int i=start;i<end/2;i++){
            temp=arr[i];
            arr[i]=arr[end-i];
            arr[end-i]=temp;
            System.out.println(arr[i]+" "+arr[end-1-i]);
        }
    }
}
