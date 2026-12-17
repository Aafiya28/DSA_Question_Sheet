package Greedy_Algorithm;

public class Jump_Game {

    public boolean canJump(int[] nums) {
        int maxIndex = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            // If the current index is beyond the furthest reachable index, we can't reach it
            if (i > maxIndex) {
                return false;
            }

            // Update the furthest index we can reach from here
            maxIndex = Math.max(maxIndex, i + nums[i]);

            // Optional early exit: if we can already reach or pass the last index
            if (maxIndex >= n - 1) {
                return true;
            }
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