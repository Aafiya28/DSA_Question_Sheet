package Greedy_Algorithm;

public class Jump_Game {

    public boolean canJump(int[] nums) {

        if(nums == null || nums.length == 0){
            return false;
        }

        int maxIndex = 0;
        int n = nums.length;

        for (int i=0; i<n; i++) {
            if (i > maxIndex) {
                return false;
            }
            maxIndex = Math.max(maxIndex, i + nums[i]);
        }
        return true;
    }

    public static void main(String[] args) {

        Jump_Game solver = new Jump_Game();

        // Reachable example: can jump past the zero at index 5
        int[] reachable = {1, 2, 4, 1, 1, 0, 2, 5};
        System.out.println("Reachable case: " + solver.canJump(reachable)); // true

        // Unreachable example: cannot cross past index 5 (value 0)
        int[] unreachable = {1, 2, 3, 1, 1, 0, 2, 5};
        System.out.println("Unreachable case: " + solver.canJump(unreachable)); // false
    }
}