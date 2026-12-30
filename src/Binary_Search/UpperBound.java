package Binary_Search;

public class UpperBound {

    //Brute-force Approach (Linear Method) --- TC: O(N), SC: O(1)
    static int upperBound_LinearS(int[] arr, int x){

        if(arr == null || arr.length == 0){
            return 0;
        }

        int n = arr.length;

        for(int i=0; i<n; i++){
            if(arr[i] > x){
                return i;
            }
        }

        return n;
    }

    //Better Approach (Recursive Method) --- TC: O(log n), SC: O(log n)
    static int upperBound_RecursiveS(int[] arr, int x){

        if(arr == null || arr.length == 0){
            return 0;
        }

        return helper(arr, x, 0, arr.length-1, arr.length);
    }

    private static int helper(int[] arr, int x, int low, int high, int ans){

        if(low > high){
            return ans;
        }

        int mid = low + (high-low)/2;

        if(arr[mid] > x){
            return helper(arr, x, low, mid-1, mid);
        }else {
            return helper(arr, x, mid+1, high, ans);
        }
    }


    //Optimal Approach (Iterative Method) --- TC: O(log n), SC: O(1)
    static int upperBound_IterativeS(int[] arr, int x ){

        if(arr == null || arr.length == 0){
            return 0;
        }

        int n=arr.length;

        int low=0;
        int high=n-1;

        int ans=n;

        while (low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] > x){
                ans=mid;
                high=mid-1;
            }else {
                low = mid+1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = {2,3,6,7,8,9,11,11,11,12};

        int target = 11;

        System.out.println("By Brute-force Approach (Linear Method) : " + upperBound_LinearS(arr,target));
        System.out.println("By Better Approach (Recursive Method) : " + upperBound_RecursiveS(arr, target));
        System.out.println("By Optimal Approach (Iterative Method) : " + upperBound_IterativeS(arr, target));

        System.out.println();
    }
}
