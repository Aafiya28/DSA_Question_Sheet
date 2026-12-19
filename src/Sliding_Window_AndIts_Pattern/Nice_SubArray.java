package Sliding_Window_AndIts_Pattern;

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
    }
}
