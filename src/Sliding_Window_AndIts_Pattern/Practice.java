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

    static int totalFruits(int[] fruits) {

        if(fruits == null || fruits.length == 0){
            return 0;
        }

        int n = fruits.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        int l = 0;
        int r = 0;
        int maxFruite = 0;


        while(r < n){
            map.put(fruits[r], map.getOrDefault(fruits[r], 0)+1);

            if(map.size() > 2){
                int leftFruite = fruits[l];
                map.put(leftFruite, map.get(leftFruite) - 1);
                if(map.get(leftFruite) == 0){
                    map.remove(leftFruite);
                }
                l++;
            }

            if(map.size() <= 2){
                maxFruite = Math.max(maxFruite,  r-l+1);
            }
            r++;
        }
        return maxFruite;
    }

    public static void main(String[] args) {

        String str = "cadbzabcd";
        System.out.println(longest_Sub_String(str));

        String s = "aababbcaacc";
        int k = 2;
        System.out.println("The longest substring with at most " + k +" distinct characters length is: " + kDistinctChar(s, k));

        int[] fruits = {1,2,1};
        System.out.println("Fruit Into Baskets " + totalFruits(fruits));
    }
}
