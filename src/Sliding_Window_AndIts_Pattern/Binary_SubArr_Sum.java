package Sliding_Window_AndIts_Pattern;

public class Binary_SubArr_Sum {

    // Condition -- Binary SubArray with sum / Count SubArray sum == k

    //Brute-force Approach -- TC:O(N^2), SC:O(1);
    static int countSubArraySumOfK(int[] arr, int goal){

        if(arr == null || arr.length == 0 || goal == 0){
            return 0;
        }

        int n = arr.length;
        int count = 0;

        for(int i=0; i<n; i++){
            int sum = 0;

            for(int j=i; j<n; j++){
                sum += arr[j];

                if(sum == goal){
                    count++;
                }
            }
        }
        return count;
    }

    //Sliding Window Approach -- TC:O(N), SC:(1)
    static int numSubArraysWithSum(int[] nums, int goal) {

        if(nums == null || nums.length == 0 || goal < 0){
            return 0;
        }

        return getCountOfSumK(nums, goal) - getCountOfSumK(nums, goal - 1);
    }

    //Sliding Window Approach Part
    private static int getCountOfSumK(int[] nums, int goal) {
        if (goal < 0) {
            return 0;
        }

        int n = nums.length;
        int left = 0;
        int right = 0;
        int sum = 0;
        int count = 0;

        while (right < n) {
            sum += nums[right];

            while (sum > goal) {
                sum -= nums[left];
                left++;
            }

            count += (right - left + 1);
            right++;
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {1,0,1,0,1};
        int goal = 2;

        System.out.println(countSubArraySumOfK(arr, goal));

        System.out.println(numSubArraysWithSum(arr, goal));
    }
}
