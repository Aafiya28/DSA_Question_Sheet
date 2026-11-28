package Recursion;

public class Sorted {

    //Brute-force Approach - TC: O(N^2), SC: O(1)
    static boolean isArrSort(int[] arr){
        if (arr == null) {
            return false; // Confirm with interviewer: return false vs. throw IllegalArgumentException
        }
        if (arr.length <= 1) {
            return true;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                // Use '>' for non-decreasing (duplicates allowed); '>=' for strictly increasing
                if (arr[i] > arr[j]) {
                    return false;
                }
            }
        }
        return true;

    }

    // Recursive Method
    static boolean isSorted(int[] arr, int idx){

        if(arr == null || arr.length < 0){
            System.out.println("Invalid Array ");
            return false;
        }

        if(idx == arr.length-1){
            return true;
        }

        if(arr[idx] >= arr[idx+1]){
            return false;
        }

        return isSorted(arr, idx+1);
    }

    //Iterative Method
    static boolean isSort(int[] arr){

        if(arr == null || arr.length < 0){
            System.out.println("Invalid Array");
            return false;
        }

        for(int i=1; i<arr.length; i++){
            if(arr[i-1] >= arr[i]){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5};

        System.out.println("Is Array Sorted : " + isSorted(arr, 0));
        System.out.println("Array Sorted: " + isSort(arr));
    }
}
