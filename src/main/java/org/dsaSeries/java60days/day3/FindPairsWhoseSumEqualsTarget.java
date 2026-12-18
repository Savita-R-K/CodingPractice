package org.dsaSeries.java60days.day3;

public class FindPairsWhoseSumEqualsTarget {
    public static void main(String[] args) {
        int target=7;
        int[] arr={2,3,4,1,0,5,5,7,4,3,6,1};
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" "+arr[j]+" at index "+i+" "+j);
                }
            }
        }
    }
}
