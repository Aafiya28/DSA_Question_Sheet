package Sliding_Window_AndIts_Pattern;

import java.util.HashMap;

public class Nice_SubArray {

    //Brute Force Approach -- Time: O(n^2), Space: O(1)
    static int numberOfSubArrays(int[] nums, int k) {
        int count = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int oddCount = 0;
            for (int j = i; j < n; j++) {
                if (nums[j] % 2 != 0) {
                    oddCount++;
                }
                if (oddCount == k) {
                    count++;
                } else if (oddCount > k) {
                    break; // No point expanding further
                }
            }
        }
        return count;
    }

    //Better Approach -- TC: O(N^2), SC: O(N);
    static int numberOfSubArray(int[] nums, int k) {
        HashMap<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // Base case: 0 odd numbers seen once

        int oddCount = 0;
        int result = 0;

        for (int num : nums) {
            oddCount += (num & 1); // Adds 1 if odd, 0 if even

            if (prefixCount.containsKey(oddCount - k)) {
                result += prefixCount.get(oddCount - k);
            }

            prefixCount.put(oddCount, prefixCount.getOrDefault(oddCount, 0) + 1);
        }
        return result;
    }

   //Optimal Approach -- TC: O(N), SC: O(1)
    static int niceSubArr(int[] arr, int k){

        return countAtMost(arr, k) - countAtMost(arr, k-1);
    }

    private static int countAtMost(int[] nums, int k) {
        if (k < 0) return 0;

        int left = 0;
        int oddCount = 0;
        int totalSubarrays = 0;

        for (int right = 0; right < nums.length; right++) {
            // Check if current number is odd
            if (nums[right] % 2 != 0) {
                oddCount++;
            }

            // Shrink window until oddCount <= k
            while (oddCount > k) {
                if (nums[left] % 2 != 0) {
                    oddCount--;
                }
                left++;
            }

            // All subarrays ending at 'right' and starting between 'left' and 'right' are valid
            totalSubarrays += (right - left + 1);
        }

        return totalSubarrays;
    }

    public static void main(String[] args) {

        int[] arr = {1,1,2,1,1};
        int k = 3;


        int result = niceSubArr(arr, k);
        System.out.println("Number of nice subarrays: " + result);

        System.out.println(numberOfSubArrays(arr, k));
        System.out.println(numberOfSubArrays(arr, k));
    }
}
