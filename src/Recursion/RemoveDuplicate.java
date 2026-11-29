package Recursion;

public class RemoveDuplicate {

    public static boolean[] map = new boolean[26];

    //Recursive Method
    static void removeDup(String str, int idx, String newString){

        if(idx == str.length()){
            System.out.println("After removing duplicates new string is: " + newString);
            return;
        }

        char currCh = str.charAt(idx);
        if(map[currCh - 'a'] == true){
            removeDup(str, idx+1, newString);
        }else {
            newString += currCh;
            map[currCh - 'a'] = true;
            removeDup(str, idx+1, newString);
        }
    }

    //Iterative Methode - TC: O(N); SC: O(N)
    static void removeDuplicate(String str){

        boolean[] map = new boolean[26];
        int n = str.length();
        String newStr = "";

        for(int i=0; i<n; i++){
            char currCh = str.charAt(i);

            if(map[currCh - 'a'] != true){
                newStr += currCh;
                map[currCh - 'a'] = true;
            }
        }

        System.out.println("Updated String : " + newStr);
    }

    public static void main(String[] args) {

        String str = "abbccda";

        removeDup(str, 0, "");
        removeDuplicate(str);
    }
}
