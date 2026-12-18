package org.dsaSeries.java60days.day3;

public class ReverseWordsInASentence {
    public static void main(String[] args) {
        String sentence= "Hello, Welcome to Coding Practice!";
        //Only String
        String revStrings= "";
        for(String str:sentence.split(" ")){
            for(int i=str.length()-1;i>=0;i--){
                revStrings+=str.charAt(i);
            }
            revStrings+=" ";
        }
        System.out.println(revStrings.trim());

        //Using string builder
        StringBuilder revSentence= new StringBuilder();
        for(String str:sentence.split(" ")){
            revSentence.append((new StringBuilder(str)).reverse()).append(" ");
        }
        System.out.println(revSentence.toString().trim());
    }
}
