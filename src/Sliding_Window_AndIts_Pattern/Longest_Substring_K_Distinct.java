package Sliding_Window_AndIts_Pattern;

import java.util.HashMap;

public class Longest_Substring_K_Distinct {

    //Better Approach -- TC: O(2N) = O(N), SC: O(K)
    static int lengthOfLongestSubstringKDist(String str, int k){

        if(str == null || str.isEmpty() || k <= 0){
            return 0;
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

            if(map.size() <= k){
                maxLen = Math.max(maxLen, r-l+1);
            }
            r++;
        }

        return maxLen;
    }

    //Optimal Solution -- TC: O(N), SC:O(K)
    static int lengthOfLongestSubstringKDistinct(String str, int k){

        if(str == null || str.isEmpty() || k <= 0){
            return 0;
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

        String str = "eceba";
        int k = 2;

        System.out.println(lengthOfLongestSubstringKDist(str, k));
        System.out.println(lengthOfLongestSubstringKDistinct(str, k));
    }
}
