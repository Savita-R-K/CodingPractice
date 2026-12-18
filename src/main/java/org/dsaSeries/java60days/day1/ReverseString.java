package org.dsaSeries.java60days.day1;


public class ReverseString {
    public static void main(String[] args) {
        String str="Selenium";
        String str1="";
        for(int i=str.length()-1;i>=0;i--){
//            str1=str1.concat(String.valueOf(str.charAt(i)));
            str1=str1+str.charAt(i);
        }
        System.out.println(str1);

        StringBuilder sb=new StringBuilder(str);
        System.out.println(sb.reverse());
    }
}
