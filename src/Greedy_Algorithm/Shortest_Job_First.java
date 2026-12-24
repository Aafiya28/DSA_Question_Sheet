package Greedy_Algorithm;

import java.util.Arrays;

public class Shortest_Job_First {

    //Shortest Job First (SJF) Algorithm
    static long shortestJobFirst(int[] arr){

        if(arr == null || arr.length == 0){
            System.out.println(0);
        }

        Arrays.sort(arr);
        int n = arr.length;
        long waitingTime = 0;
        long brustTime = 0;

        for(int i=0; i<n-1; i++){
            brustTime += arr[i];
            waitingTime += brustTime;
        }

        return waitingTime/n;
    }

    public static void main(String[] args) {

        int[] arr = {4,7,1,2,3};

        System.out.println(shortestJobFirst(arr)); // Expected Output: 4 (20/5)
    }
}
