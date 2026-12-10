package Sliding_Window_AndIts_Pattern;

public class Longest_Repeating_Ch_Replacement {

    //Better (Sliding Window) -- TC:O(N), SC:O(1)
    static int getLongestRepCh(String str, int k){

        if(str == null || str.length() == 0){
            return 0;
        }

        if(k >= str.length()){
            return str.length();
        }

        int n = str.length();
        int left = 0;
        int right = 0;

        int[] freq = new int[26];
        int maxFreq = 0;
        int maxLen = 0;

        while (right < n){

            char ch = str.charAt(right);
            freq[ch - 'A']++;

            if(freq[ch-'A'] > maxFreq){
                maxFreq = freq[ch-'A'];
            }

            while ( (right-left+1) - maxFreq > k){
                char leftCh = str.charAt(left);
                freq[leftCh - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right-left+1);
            right++;
        }
        return maxLen;
    }

    public static void main(String[] args) {

        String str = "AABABBA";
        int k = 2;

        System.out.println("Longest kth Repeating Char Replacement is: " + getLongestRepCh(str, k));
    }
}
