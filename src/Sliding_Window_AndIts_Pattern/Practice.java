package Sliding_Window_AndIts_Pattern;

import java.util.*;

public class Practice {

    static int longest_Sub_String(String str){

        int n = str.length();
        int maxLen = 0;

        for(int i=0; i<n; i++){
            boolean[] seen = new boolean[256];
            for(int j=i; j<n; j++){
                char ch = str.charAt(j);
                if(seen[ch]){
                    break;
                }
                seen[ch] = true;
                int len = j-i+1;
                maxLen = Math.max(maxLen, len);
            }
        }

        return maxLen;
    }

    static int kDistinctChar(String s, int k) {
        //your code goes here

        if(s == null || s.isEmpty() || k <= 0){
            return 0;
        }

        if(k > s.length()){
            return s.length();
        }

        int n = s.length();
        int l = 0;
        int r = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        int maxLen = 0;

        while(r < n){
            char rightCh = s.charAt(r);
            map.put(rightCh, map.getOrDefault(rightCh, 0)+1);

            if(map.size() > k){
                char leftch = s.charAt(l);

                map.put(leftch, map.get(leftch) - 1);
                if(map.get(leftch) == 0){
                    map.remove(leftch);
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

        String str = "cadbzabcd";
        System.out.println(longest_Sub_String(str));

        String s = "aababbcaacc";
        int k = 2;
        System.out.println("The longest substring with at most " + k +" distinct characters length is: " + kDistinctChar(s, k));
    }
}
