package org.dsaSeries.java60days.day2;

public class FindMissingNumberInSeries {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 5};
        int n = arr[arr.length-1];
        int sum = n*(n+1)/2;
        int origSum=0;
        for(int i:arr){
            origSum+=i;
        }
        System.out.println(sum-origSum);

//        String str1="JAVA";
//        String str2="";
//        for(int i=0;i<str1.length();i++){
//            str2=str2+str1.charAt(i);
//        }
//        System.out.println(str2);
    }
}
