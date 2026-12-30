package Binary_Search;

public class LowerBound {

    //Lower Bound of X : array[idx] >= X

    //Brute-force Approach ( Linear Method) --- TC: O(n), SC: O(1);
    static int lb_linerMethod(int[] arr, int target){

        if(arr == null || arr.length == 0){
            return 0;
        }

        int n = arr.length;

        for(int i=0; i<n; i++){
            if(arr[i] >= target){
                return i;
            }
        }

        return n;
    }

    //Better Approach (Recursive Method) --- TC: O(log n), SC: O(log n);
    static int lowerBoundRecursive(int[] arr, int target) {
        if(arr == null || arr.length == 0){
            return 0;
        }

        return helper(arr, target, 0, arr.length - 1, arr.length);
    }

    private static int helper(int[] arr, int target, int low, int high, int ans) {
        if (low > high) {
            return ans;
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] >= target) {
            return helper(arr, target, low, mid - 1, mid);
        } else {
            return helper(arr, target, mid + 1, high, ans);
        }
    }

    //Optimal Solution (Iterative Binary Search) --- TC: O(log n), SC: O(1);
    static int lower_Bound_Search(int[] arr, int target){

        if(arr == null || arr.length == 0){
            return 0;
        }

        int n = arr.length;

        int low = 0;
        int high = n-1;

        int ans = n;

        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] >= target){
                ans = mid;
                high = mid-1;
            }else {
                low = mid+1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {1,3,4,5,6,7,8,9};
        int target = 18;

        System.out.println("By Brute-force Approach (Linear Method) : " + lb_linerMethod(arr,target));
        System.out.println("By Better Approach (Recursive Method) : " + lowerBoundRecursive(arr, target));
        System.out.println("By Optimal Approach (Iterative Method) : " + lower_Bound_Search(arr, target));
    }
}
