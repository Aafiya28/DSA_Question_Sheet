package Sliding_Window_AndIts_Pattern;

public class L1_Constant_Window {

    static long maxSumOfKConsecutive(int[] arr, int k){

        if(arr == null || arr.length == 0 || k <= 0 || arr.length < k){
            return -1;
        }

        int n = arr.length;
        int l = 0;
        int r = k-1;

        long sum = 0;

        for(int i=l; i<=r; i++){
            sum += arr[i];
        }

        long maxSum = sum;

        while (r < n-1){
            sum = sum - arr[l];
            l++;
            r++;
            sum = sum + arr[r];

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {-1,2,3,3,4,5,2};
        int[] nums = {-2, 1, 2, 3, -1, 4,5};
        int k = 4;

        System.out.println(maxSumOfKConsecutive(nums, k));
    }
}
