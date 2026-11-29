package Recursion;

import java.util.ArrayList;

public class SubSequences {

    static void allSubSeq(String str, int idx, String newStr) {

        if(idx == str.length()){
            System.out.println("Sub Sequence of actual String '" + str + "' is: " + newStr);
            return;
        }

        char currChar = str.charAt(idx);

        //to be
        allSubSeq(str, idx+1, newStr+currChar);

        //not to be
        allSubSeq(str, idx+1, newStr);
    }

    //Iterative Method
    static void allSubSequence(String str){

        if(str == null || str.length() == 0){
            System.out.println("Invalid String");
            return;
        }

        ArrayList<String> subsequences = new ArrayList<>();
        subsequences.add(""); // Start with empty subsequence

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int currentSize = subsequences.size();

            // Build new subsequences by appending 'ch' to each existing one
            for (int j = 0; j < currentSize; j++) {
                subsequences.add(subsequences.get(j) + ch);
            }
        }

        for (String seq : subsequences) {
            System.out.println(seq);
        }
    }

    public static void main(String[] args) {

        String str = "abc";

        allSubSeq(str, 0, "");
        allSubSequence(str);
    }
}
