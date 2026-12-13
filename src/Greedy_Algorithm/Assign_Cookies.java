package Greedy_Algorithm;

import java.util.*;

public class Assign_Cookies {

    static int getAssignCookies(int[] g, int[] s){

        Arrays.sort(g);
        Arrays.sort(s);

        int child = 0;
        int cookie = 0;

        while (child < g.length && cookie < s.length) {
            if (s[cookie] >= g[child]) {
                child++; // Current child is satisfied
            }
            cookie++; // Move to the next cookie regardless
        }

        return child;
    }

    public static void main(String[] args) {

        int[] g = {1,2};
        int[] s = {1,2,3};

        System.out.println(getAssignCookies(g, s));
    }
}
