package Greedy_Algorithm;

import java.util.Arrays;

public class Shortest_Job_First {

    //Shortest Job First (SJF) Algorithm
    static long shorstestJobFirst(int[] arr){

        if(arr == null || arr.length == 0){
            System.out.println(0);
        }

        int n = arr.length;
        int waitingTime = 0;

        Arrays.sort(arr);
        for(int i=0; i<n; i++){

            for(int j=0; j<i; j++){
                waitingTime += arr[j];
                //to be continue
            }
        }

        return waitingTime/n;
    }

    public static void main(String[] args) {

        int[] arr = {4,7,1,2,3};

        System.out.println(shorstestJobFirst(arr));;
    }
}
