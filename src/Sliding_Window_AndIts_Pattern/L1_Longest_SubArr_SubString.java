package Sliding_Window_AndIts_Pattern;

public class L1_Longest_SubArr_SubString {

    //Longest SubArray/ SubString Length where (sum <= k)

    //Brute-force Approach -- TC: O(N^2), SC: O(1)
    static int longestSubArrayOfK(int[] arr, int K){

        if(arr == null ||  arr.length == 0 ){
            return -1;
        }

        int n = arr.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += arr[j];
                if (sum <= K) {
                    maxLen = Math.max(maxLen, j - i + 1);
                } else {
                    break; // Assumes all elements are non-negative
                }
            }
        }

        return maxLen;
    }

    //Better Approach -- TC: O(N+N), SC: O(1)
    static long longestSubArrLength(int[] arr, int K){

        if(arr == null || arr.length == 0){
            return -1;
        }

        int n = arr.length;
        int l = 0;
        int r = 0;
        int sum = 0;
        int maxLen = 0;

        while (r < n){
            sum += arr[r];

            while (sum > K){
                sum -= arr[l];
                l++;
            }

            if (sum <= K){
                maxLen = Math.max(maxLen, r-l+1);
            }
            r++;
        }

        return maxLen;
    }

    // Optimal Approach : TC: O(N), SC:O(1)
    static long longestSubArrLen(int[] arr, int K){

        if(arr == null || arr.length == 0){
            return -1;
        }

        int n = arr.length;
        int l = 0;
        int r = 0;
        int sum = 0;
        int maxLen = 0;

        while (r < n){
            sum += arr[r];

            if (sum > K){
                sum -= arr[l];
                l++;
            }

            if (sum <= K){
                maxLen = Math.max(maxLen, r-l+1);
            }
            r++;
        }

        return maxLen;
    }
    public static void main(String[] args) {

        int[] arr = {2,5,1,7,10};
        int K = 14;

        System.out.println("Brute-force Approach: " + longestSubArrayOfK(arr, K));
        System.out.println("Better Approach: " + longestSubArrLength(arr, K));
        //The only difference b\w better and optimal approach is replace 2nd while() with if() when finding only longest length.
        System.out.println("Optimal Approach: " + longestSubArrLen(arr, K));
    }
}
