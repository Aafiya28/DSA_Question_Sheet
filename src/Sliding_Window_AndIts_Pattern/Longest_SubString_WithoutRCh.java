package Sliding_Window_AndIts_Pattern;

import java.util.*;

public class Longest_SubString_WithoutRCh {

    //Longest SubString Without Repeating character

    //Brute-force Approach -- TC: O(N^3), SC: O(1)
    static int longestSubStr(String str){

        if(str == null || str.length() == 0){
            System.out.print("Invalid String ");
            return -1;
        }

        int maxLen = 0;
        for(int i=0; i<str.length(); i++){
            for(int j=0; j<str.length(); j++){
                if(allUnique(str, i, j)){
                    maxLen = Math.max(maxLen, j-i+1);
                }
            }
        }

        return maxLen;
    }

    private static boolean allUnique(String s, int start, int end) {
        Set<Character> seen = new HashSet<>();
        for (int k = start; k <= end; k++) {
            char c = s.charAt(k);
            if (!seen.add(c)) {
                return false;
            }
        }
        return true;
    }

    //Better Approach
    static int LongestSubString(String str){

        if(str == null || str.length() == 0){
            return -1;
        }

        int n = str.length();
        int maxLen = 0;

        for(int i=0; i<n; i++){
            boolean[] seen = new boolean[256];
            for(int j=i; j<n; j++){
                char c = str.charAt(j);
                if(seen[c] == true){
                    break;
                }

                seen[c] = true;
                maxLen = Math.max(maxLen, j-i+1);
            }
        }
        return maxLen;
    }

     //Sliding Window Approach: TC: 0(N), SC: O(1)
    static int longestSubStrLen(String str){

        if(str == null || str.length() == 0){
            return -1;
        }

        int[] lastIdx = new int[256];
        Arrays.fill(lastIdx, -1);

        int n = str.length();
        int l = 0;
        int r = 0;

        int maxLen = 0;

        while (r < n){
            char ch = str.charAt(r);

            if(lastIdx[ch] >= l){
                l = lastIdx[ch]+1;
            }

            lastIdx[ch] = r;
            maxLen = Math.max(maxLen, r-l+1);
            r++;
        }

        return maxLen;
    }

    public static void main(String[] args) {

        String str = "cadbzabcd";

        System.out.println(longestSubStr(str));
        System.out.println(LongestSubString(str));

        System.out.println(longestSubStrLen(str));
    }
}
