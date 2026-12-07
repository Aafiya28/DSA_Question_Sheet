package Sliding_Window_AndIts_Pattern;

import java.util.HashMap;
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

    // Better (Sliding Window) Approach -- TC: O(2N)= O(N), SC: O(1)
    static int getTotalFruits(int[] fruit){

        if(fruit == null|| fruit.length == 0){
            return 0;
        }

        int n = fruit.length;
        int l = 0;
        int r = 0;
        int maxFruits = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        while (r < n){
            map.put(fruit[r], map.getOrDefault(fruit[r], 0) + 1);

            if(map.size() > 2){
                int leftFruit = fruit[l];
                map.put(leftFruit, map.get(leftFruit) - 1);
                if(map.get(leftFruit) == 0){
                    map.remove(leftFruit);
                }
                l++;
            }

            if(map.size() <= 2){
                maxFruits = Math.max(maxFruits, r-l+1);
            }
            r++;
        }

        return maxFruits;
    }

    static int getTotalFruitsInBasket(int[] fruit){

        if(fruit == null || fruit.length == 0){
            return 0;
        }

        int n = fruit.length;
        int l = 0;
        int r = 0;
        int maxFruits = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        while (r < n){
            map.put(fruit[r], map.getOrDefault(fruit[r], 0) + 1);

            if(map.size() > 2){
                int leftFruit = fruit[l];
                map.put(leftFruit, map.get(leftFruit) - 1);
                if(map.get(leftFruit) == 0){
                    map.remove(leftFruit);
                }
                l++;
            }

            if(map.size() <= 2){
                maxFruits = Math.max(maxFruits, r-l+1);
            }
            r++;
        }

        return maxFruits;
    }

    public static void main(String[] args) {

        int[] fruits = {3,3,3,1,2,1,1,2,3,3,4};

        System.out.println("By Brute Force Approach Total Fruits into Basket are: " + totalFruit(fruits));
        System.out.println("By Sliding Window(Better) Approach Total Fruits into Basket are: " + getTotalFruits(fruits));
        System.out.println("By Optimal Approach Total Fruits into Basket are: " + getTotalFruitsInBasket(fruits));
    }
}
