package Binary_Search;

public class BinarySearch {

    //Iterative Method -- TC: O(log n), SC: O(1);
    static int binarySearch(int[] nums, int target){

        if(nums == null || nums.length == 0){
            return -1;
        }

        int left = 0;
        int right = nums.length-1;

        while(left <= right){

            int mid = left + (right-left)/2;

            if(nums[mid] == target){
                return mid;
            }else if(target > nums[mid]){
                left = mid+1;
            }else {
                right = mid-1;
            }
        }

        return -1;
    }

    //Recursive Method --- TC: O(log n), SC: O(log n)
    static int binarySearchByRec(int[] nums, int start, int end, int target){

        if(start > end){
            return -1;
        }

        int mid = start + (end-start)/2;

        if(nums[mid] == target){
            return mid;
        }else if(target > nums[mid]){
            return binarySearchByRec(nums, mid+1, end, target);
        }else {
            return binarySearchByRec(nums, start, mid-1, target);
        }
    }

    public static void main(String[] args) {

        int[] arr = {-1,0,3,5,9,12};
        int target = 9;

        System.out.println("By Iterative Method : " + binarySearch(arr, target));

        System.out.println("By Recursive Method : " + binarySearchByRec(arr, 0, arr.length-1, target));
    }
}
