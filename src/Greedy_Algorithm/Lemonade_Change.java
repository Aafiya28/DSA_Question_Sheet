package Greedy_Algorithm;

public class Lemonade_Change {

    static boolean lemonadeChange(int[] bills) {
        int fiveCount= 0;
        int tenCount = 0;

        for (int bill : bills) {
            if (bill == 5) {
                // Customer pays with $5, no change needed
                fiveCount++;
            } else if (bill == 10) {
                // Customer pays with $10, need to return one $5
                if (fiveCount > 0) {
                    fiveCount--;
                    tenCount++;
                } else {
                    return false;
                }
            } else {
                // Customer pays with $20, need to return $15
                // Greedy choice: prioritize giving one $10 and one $5 first
                if (tenCount > 0 && fiveCount > 0) {
                    tenCount--;
                    fiveCount--;
                } else if (fiveCount >= 3) {
                    fiveCount -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        int[] arr = {5,5,5,10,20};
        int[] nums = {5,5,10,10,20};

        System.out.println(lemonadeChange(arr));
        System.out.println(lemonadeChange(nums));
    }
}
