package Sliding_Window_AndIts_Pattern;

import java.util.HashMap;

public class Longest_Substring_K_Distinct {

    //Brute-force Approach -- TC: O(N^2), SC: O(k)
     static int kDistinctChars(String str, int k) {

        if(str == null || str.isEmpty() || k <= 0){
            return 0;
        }

        if(k >= str.length()){
            return str.length();
        }
        int maxLen = 0;
        int n = str.length();
        HashMap<Character, Integer> mpp = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mpp.clear();
            for (int j = i; j < n; j++) {
                char ch = str.charAt(j);
                mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);

                if (mpp.size() <= k) {
                    maxLen = Math.max(maxLen, j - i + 1);
                } else {
                    break;
                }
            }
        }
        return maxLen;
    }

    //Better Approach -- TC: O(2N) = O(N), SC: O(K)
    static int lengthOfLongestSubstringKDist(String str, int k){

        if(str == null || str.isEmpty() || k <= 0){
            return 0;
        }

        if(k >= str.length()){
            return str.length();
        }

        int n = str.length();
        int l = 0;
        int r = 0;
        int maxLen = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        while (r < n){
            char ch = str.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k){
                char leftChar = str.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                if(map.get(leftChar) == 0){
                    map.remove(leftChar);
                }
                l++;
            }

            maxLen = Math.max(maxLen, r-l+1);
            r++;
        }

        return maxLen;
    }

    //Optimal Solution -- TC: O(N), SC:O(K)
    static int lengthOfLongestSubstringKDistinct(String str, int k){

        if(str == null || str.isEmpty() || k <= 0){
            return 0;
        }

        if(k > str.length()){
            return str.length();
        }

        int n = str.length();
        int l = 0;
        int r = 0;
        int maxLen = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        while (r < n){
            char ch = str.charAt(r);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            if(map.size() > k){
                char leftChar = str.charAt(l);
                map.put(leftChar, map.get(leftChar) - 1);
                if(map.get(leftChar) == 0){
                    map.remove(leftChar);
                }
                l++;
            }

            if(map.size() <= k){
                maxLen = Math.max(maxLen, r-l+1);
            }
            r++;
        }

        return maxLen;
    }

    public static void main(String[] args) {

        String str = "aaabbccd";
        int k = 2;

        System.out.println(kDistinctChars(str, k));
        System.out.println(lengthOfLongestSubstringKDist(str, k));
        System.out.println(lengthOfLongestSubstringKDistinct(str, k));
    }
}
