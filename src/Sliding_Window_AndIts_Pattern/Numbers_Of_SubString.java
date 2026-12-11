package Sliding_Window_AndIts_Pattern;

public class Numbers_Of_SubString {

    //Brute-force Approach -- TC:O(N^2), SC:O(1)
    static int numberOfSubStrings(String s){

        if(s == null || s.length() < 3){
            return 0;
        }

        int n = s.length();
        int occurrence = 0;

        for(int i=0; i<n; i++){
            int[] set = new int[3];
            for(int j=i; j<n; j++){
                char ch = s.charAt(j);
                set[ch - 'a'] = 1;

                if(set[0] + set[1] + set[2] == 3){
                    occurrence++;
                }
            }
        }
        return occurrence;
    }

    //Sliding Window Approach -- TC:O(N), SC: ?
    static int getNoOfSubStr(String str){

        if(str == null || str.length() < 3){
            return 0;
        }

        int n = str.length();
        int l = 0;
        int r = 0;

        int occurrence = 0;

        while (r < n){
            char ch = str.charAt(r);

            int[] set = new int[3];
            while(set.length <= 3){
                //to be continue.................................
            }
        }

        return occurrence;
    }

    public static void main(String[] args) {

        String s = "bbacba";

        System.out.println("Number of substrings containing at least one occurrence of all these characters a, b and c are: " + numberOfSubStrings(s));
        System.out.println(numberOfSubStrings(s));
    }
}
