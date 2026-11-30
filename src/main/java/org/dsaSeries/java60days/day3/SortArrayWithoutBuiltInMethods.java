package org.dsaSeries.java60days.day3;

public class SortArrayWithoutBuiltInMethods {
    public static void main(String[] args) {
        int[] arr={20,45,10,35,5,22};
        int temp;
        for(int i=0;i< arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++) {
                if (arr[i] > arr[j]) {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
            System.out.println(arr[i]);
        }

    }
}
