package Greedy_Algorithm;

public class LemondeChange {

    static boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;

        for (int bill : bills) {
            if (bill == 5) {
                // Customer pays with $5, no change needed
                five++;
            } else if (bill == 10) {
                // Customer pays with $10, need to return one $5
                if (five > 0) {
                    five--;
                    ten++;
                } else {
                    return false;
                }
            } else {
                // Customer pays with $20, need to return $15
                // Greedy choice: prioritize giving one $10 and one $5 first
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] arr = {5,5,5,10,20};

        System.out.println(lemonadeChange(arr));
    }
}
