package Binary_Search;

public class Floor_and_Ceil {

    //Brute-force Approach (Linear Method) --- TC: O(n), SC: (1);
    static int[] getFloor_Ceil_L
    (int[] nums, int x){

        if(nums == null || nums.length == 0){
            return new int[]{-1,-1};
        }

        int floor = -1;
        int ceil = -1;

        for (int num : nums) {
            if (num <= x) {
                floor = num;
            }
            if (num >= x && ceil == -1) {
                ceil = num;
            }
        }

        return new int[] {floor, ceil};
    }

    //Better Approach (Recursive Method) --- TC: O(log n), SC: O(log n);
    static int[] getFloorAndCeilR(int[] nums, int x){

        return helper(nums, 0, nums.length-1, x, -1, -1);
    }

    private static int[] helper(int[] nums, int left, int right, int x, int floor, int ceil) {
        if (left > right) {
            return new int[]{floor, ceil};
        }

        int mid = left + (right - left) / 2;

        if (nums[mid] == x) {
            return new int[]{nums[mid], nums[mid]};
        } else if (nums[mid] < x) {
            return helper(nums, mid + 1, right, x, nums[mid], ceil);
        } else {
            return helper(nums, left, mid - 1, x, floor, nums[mid]);
        }
    }

    //Optimal Approach (Iterative Method) --- TC: O(log n), SC: O(1)
    static int[] getFloor_Ceil(int[] nums, int x){

        if(nums == null || nums.length == 0){
            return new int[]{-1,-1};
        }

        int left = 0;
        int right = nums.length-1;

        int floor = -1;
        int ceil = -1;

        while (left <= right){

            int mid = left + (right-left)/2;

            if(nums[mid] == x){
                return new int[]{nums[mid], nums[mid]};
            }else if(nums[mid] < x){
                floor = nums[mid];
                left = mid+1;
            }else  {
                ceil = nums[mid];
                right = mid-1;
            }
        }

        return new int[]{floor, ceil};
    }

    public static void main(String[] args) {

        int[] nums = {3,4,4,7,8,10};
        int x = 5;

        int[] arr = {8,8,8,8};
        int a = 8;

        int[] result1 = getFloor_Ceil_L(arr, a);
        System.out.println("Floor & Ceil by Brute-force Approach(Linear Method): " + result1[0]  + " & " + result1[1]);

        int[] result2 = getFloorAndCeilR(nums, x);
        System.out.println("Floor & Ceil by Better Approach(Recursive Method): " + result2[0]  + " & " + result2[1]);

        int[] result = getFloor_Ceil(nums, x);
        System.out.println("Floor & Ceil by Optimal Approach(Iterative Method): " + result[0]  + " & " + result[1]);
    }
}
