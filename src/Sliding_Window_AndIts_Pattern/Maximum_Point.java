package Sliding_Window_AndIts_Pattern;

public class Maximum_Point {

    static int maxPoint(int[] arr, int K){

        if(arr == null || arr.length == 0){
            return -1;
        }

        int n = arr.length;
        int lSum = 0;
        int rSum = 0;
        int maxSum = 0;

        for(int i=0; i<K; i++){
            lSum += arr[i];
        }

        int rIndex = n-1;
        for(int i=K-1; i>=0; i--){
            lSum -= arr[i];
            rSum += arr[rIndex];
            rIndex--;

            maxSum = Math.max(maxSum, lSum+rSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        int[] arr = {6,2,3,4,7,2,1,7,1};
        int K = 4;

        System.out.println("Brute-force Approach: " + maxPoint(arr, K));
    }
}
