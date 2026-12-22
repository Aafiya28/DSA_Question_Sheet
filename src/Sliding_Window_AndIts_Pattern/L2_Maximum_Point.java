package Sliding_Window_AndIts_Pattern;

public class L2_Maximum_Point {

    static int maxPoint(int[] arr, int K){

        if(arr == null || arr.length == 0){
            return -1;
        }

        int n = arr.length;
        int leftSum = 0;

        for(int i=0; i<K; i++){
            leftSum += arr[i];
        }

        int maxScore = leftSum;
        int rightSum = 0;
        int rightIndex = n-1;

        for(int i=K-1; i>=0; i--){
            leftSum -= arr[i];
            rightSum += arr[rightIndex--];

            maxScore = Math.max(maxScore, leftSum+rightSum);
        }

        return maxScore;
    }

    public static void main(String[] args) {

        int[] arr = {6,2,3,4,7,2,1,7,1};
        int K = 4;

        System.out.println("Brute-force Approach: " + maxPoint(arr, K));
    }
}
