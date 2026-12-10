package Arrays;

public class Longest_Consecutive_Sequence {

    //Brute-force approach - TC:
    static boolean linearSearch(int[] nums, int target){

        for(int num : nums){
            if(num == target){
                return true;
            }
        }
        return false;
    }

    static int longestConsecutiveSeq(int[] arr){
        if(arr == null || arr.length == 0){
            return -1;
        }
        int n = arr.length;
        int maxlen = 1;

        for(int i=0; i<n; i++){
            int x = arr[i];
            int count = 1;
            while (linearSearch(arr, x+1)){
                x++;
                count++;
            }
            maxlen = Math.max(maxlen, count);
        }
        return maxlen;
    }

    //Better (Sliding Window) -- TC: O(N), SC:O(26);
    static int getLongestConsecutiveSeq(int[] arr){

        //To be continue..........
        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {102, 4, 100, 1, 101, 3, 2, 1};
        System.out.println(longestConsecutiveSeq(arr));
    }
}
