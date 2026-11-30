package Arrays;
import java.util.*;

public class MajorityElementAll {

    //Brute-force Approach - TC:O(N^2), SC: O(1)
    static List<Integer> majorityEleB (int[]arr){

        ArrayList<Integer> list = new ArrayList<>();

        if(arr == null || arr.length == 0){
            return list;
        }

        int n = arr.length;

        for(int i=0; i<n; i++){
            int count = 0;
            for(int j=0; j<n; j++){
                if(arr[i] == arr[j]){
                    count++;
                }
            }

            if(count > n/3 && !list.contains(arr[i])){
                list.add(arr[i]);
            }
        }

        return list;
    }

    // Better Approach - TC: O(N), SC:O(N)
    static List<Integer> majorityEleBT(int[] arr){

        List<Integer> list = new ArrayList<>();

        if(arr == null || arr.length == 0){
            return list;
        }

        int n = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : arr){
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);

            if(freq > n/3){
                list.add(num);
            }
        }

        return list;
    }

    static List<Integer> majorityElementOpt(int[] arr){

        List<Integer> list = new ArrayList<>();

        if(arr == null || arr.length == 0){
            return list;
        }

        int n = arr.length;

        for(int value : arr){

        }

        return list;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 3, 5, 1, 3, 1, 5, 1};
        int[] nums = {1,2};

        List<Integer> result = majorityEleBT(arr);

        for (int num : result){
            System.out.print(num + ", ");
        }
    }
}
