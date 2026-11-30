package org.dsaSeries.java60days.day1;


public class ReverseString {
    public static void main(String[] args) {
        String str="Selenium";
        for(int i=str.length()-1;i>=0;i--){
            System.out.print(str.charAt(i));
        }

        StringBuilder sb=new StringBuilder(str);
        System.out.println(sb.reverse());
    }
}
