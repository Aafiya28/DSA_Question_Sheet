package Sliding_Window_AndIts_Pattern;

public class Nice_SubArray {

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
//        niceSubArr(arr, k);

    }
}
