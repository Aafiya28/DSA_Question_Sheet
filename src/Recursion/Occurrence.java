package Recursion;

import java.util.*;

public class Occurrence {

    //Find 1st and last occurrence of element
    //1. Iterative Method
    static void occur(String str, char element){

        if(str.length() < 0){
            System.out.println("String is empty");
            return;
        }

        int n = str.length();
        int first = -1;
        int last = -1;

        for(int idx = 0; idx<n; idx++){
            char ch = str.charAt(idx);

            if(ch == element){
                if(first == -1){
                    first = idx;
                    last = idx;
                }else {
                    last = idx;
                }
            }
        }

        System.out.println("Element to find its occurrence is: '" + element +  "'");
        System.out.println("First Occurrence is : " + first + " & Last Occurrence is : " + last );
    }

    //2. Recursive Method
    int first = -1;
    int last = -1;
    static void recursiveMethodOccur(String str, char element, int idx){

        if(str == null || str.length() < 0){
            System.out.println("Invalid String");
        }

//        if(str.contains(element)== false){
//            System.out.println("Invalid Character");
//        }
//
//
//        if(str.charAt(idx) == element){
//            if(first == -1){
//                first = idx;
//            }else {
//                last = idx;
//            }
//        }

    }

    public static void main(String[] args) {

        String str = "abaacdaefaah";
        char ch = 'a';

        occur(str, ch);
    }
}
