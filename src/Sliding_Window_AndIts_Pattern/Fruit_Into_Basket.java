package Sliding_Window_AndIts_Pattern;

import java.util.HashSet;

public class Fruit_Into_Basket {

    //Brute Force Approach -- TC: O(N^2), SC: O(1)
    static int totalFruit(int[] fruits){

        if(fruits == null || fruits.length == 0){
            return 0;
        }

        int n = fruits.length;
        int maxFruits = 0;


        for(int i=0; i<n; i++){
            HashSet<Integer> set = new HashSet<>();

            for(int j=i; j<n; j++){
                set.add(fruits[j]);

                if(set.size() > 2){
                    break;
                }

                maxFruits = Math.max(maxFruits, j-i+1);
            }
        }

        return maxFruits;
    }

    public static void main(String[] args) {

        int[] fruits = {3,3,3,1,2,1,1,2,3,3,4};

        System.out.println(totalFruit(fruits));
    }
}
