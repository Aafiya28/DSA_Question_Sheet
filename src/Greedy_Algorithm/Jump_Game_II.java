package Greedy_Algorithm;

public class Jump_Game_II {

    // Greedy Algorithm -- Optimal Solution - TC: O(N), SC: O(1);
    static int jumps(int[] nums){

        if(nums == null || nums.length == 0){
            return 0;
        }

        int n = nums.length;
        int maxIdx = 0;
        int currentEnd = 0;
        int jumps = 0;

        for(int i=0; i<n-1; i++){
            maxIdx = Math.max(maxIdx, i + nums[i]);

            if(i == currentEnd){
                jumps++;
                currentEnd = maxIdx;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {

        int[] nums = {2, 3, 1, 1, 4};

        System.out.println("Jumps : " + jumps(nums)); // Jump from index 0 → 1 → 4 (2 jumps).
    }
}
