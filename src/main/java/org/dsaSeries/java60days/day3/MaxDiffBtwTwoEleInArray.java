package org.dsaSeries.java60days.day3;

public class MaxDiffBtwTwoEleInArray {
    public static void main(String[] args) {
        //arr[j]-arr[i]=maxDiff but j>i
        int[] arr = {5, 7, 1, 5, 3, 6, 4};
        int min=arr[0];
        int maxDiff=Integer.MIN_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i]-min>maxDiff){
                maxDiff=arr[i]-min;
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(maxDiff);
    }
}
