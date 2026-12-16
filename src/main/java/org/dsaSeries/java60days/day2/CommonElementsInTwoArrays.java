package org.dsaSeries.java60days.day2;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

//Frequency of each element in an array.
//Remove duplicates from an array.
//Sort an array without built-in methods.
//Check whether two strings are anagrams.
//Find the first repeating element.
//Find pairs whose sum equals a target.
//Reverse words in a sentence.
//Rotate an array.
public class CommonElementsInTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 4, 5};
        int[] arr2 = {3, 3, 4, 5, 6, 7};
//        ArrayList<Integer> al1=new ArrayList<>();
//        for(int i:arr1){
//            al1.add(i);
//        }
//        ArrayList<Integer> al2=new ArrayList<>();
//        for(int i:arr2){
//            al2.add(i);
//        }
//        System.out.println(al1.retainAll(al2));
//        System.out.println(al1);
//
        Set<Integer> set1=new LinkedHashSet<>();
        Set<Integer> set2=new LinkedHashSet<>();
        for(int i:arr1){
            set1.add(i);
        }
        for(int i:arr2){
            if(set1.contains(i)){
                set2.add(i);
            }
        }
        for(int i :set2){
            System.out.println(i);
        }

    }
}
