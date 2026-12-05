package Sliding_Window_AndIts_Pattern;

public class Max_Consecutive_One_III {

    /* Max_Consecutive_One_III is equal to finding the longest subArray containing at most k zeros */

    //Brute-force Approach -- TC: O(N^2), SC:O(1)
    static int maxConsecutiveOnce(int[] nums, int k){

        // 1. Edge-case guards (confirm expected return values with interviewer)
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (k < 0) {
            throw new IllegalArgumentException("k cannot be negative");
        }
        // Optional fast path: if k >= array length, we can flip every 0
        if (k >= nums.length) {
            return nums.length;
        }

        int n = nums.length;
        int maxLen = 0;

        for(int i=0; i<n; i++){
            int zeros = 0;
            for(int j=i; j<n; j++){

                if(nums[j] == 0){
                    zeros++;
                }

                if(zeros <= k){
                    int currLen = j-i+1;
                    maxLen = Math.max(maxLen, currLen);
                }else {
                    break;
                }
            }
        }

        return maxLen;
    }

    //Sliding Window - Better Approach -- TC: O(2N)= O(N), SC: O(1).
    static int maxConsecutiveOneIII(int[] nums, int k){

        // 1. Edge-case guards (confirm expected return values with interviewer)
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (k < 0) {
            throw new IllegalArgumentException("k cannot be negative");
        }
        // Optional fast path: if k >= array length, we can flip every 0
        if (k >= nums.length) {
            return nums.length;
        }

        int n = nums.length;
        int l = 0;
        int r = 0;
        int zeros = 0;
        int maxLen = 0;

        while (r<n){

            if(nums[r] == 0){
                zeros++;
            }

            while (zeros > k) {
                if (nums[l] == 0) {
                    zeros--;
                }
                l++;
            }

            if(zeros <= k){
                int len = r-l+1;
                maxLen = Math.max(maxLen, len);
            }

            r++;
        }

        return maxLen;
    }

    //Optimal Approach -- TC: O(N), SC:O(1)
    static int maxConsecutiveOnce_III(int[] nums, int k){

        // 1. Edge-case guards (confirm expected return values with interviewer)
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (k < 0) {
            throw new IllegalArgumentException("k cannot be negative");
        }
        // Optional fast path: if k >= array length, we can flip every 0
        if (k >= nums.length) {
            return nums.length;
        }

        int n = nums.length;
        int l =0;
        int r = 0;
        int zeros = 0;
        int maxLen = 0;

        while(r < n){

            if(nums[r] == 0){
                zeros++;
            }

            if(zeros > k){
                if(nums[l] == 0){
                    zeros--;
                }
                l++;
            }

            if(zeros <= k){
                int len = r-l+1;
                maxLen = Math.max(maxLen, len);
            }
            r++;
        }
        return maxLen;
    }

    public static void main(String[] args) {

        int[] nums = {1,1,1,0,0,0,1,1,1,1,0};
        int k = 3;

        System.out.println(maxConsecutiveOnce(nums, k));
        System.out.println("By Sliding Window Approach: " + maxConsecutiveOneIII(nums, k));
        System.out.println("Optimal Approach: " + maxConsecutiveOnce_III(nums, k));
    }
}
