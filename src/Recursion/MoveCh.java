package Recursion;

public class MoveCh {

    //Move all X into last
    //Iterative Method
    static void moveX(String str, char ch){

        if(str == null || str.length()  == 0){
            System.out.println("Invalid String");
        }

        int n = str.length();
        int count = 0;

        StringBuilder newString = new StringBuilder();

        for(int i=0; i<n; i++){
            char curr = str.charAt(i);
            if(curr != ch){
                newString.append(curr);
            }else {
                count++;
            }
        }

        for(int i=0; i<count; i++){
            newString.append('x');
        }

        System.out.println(newString);
    }

    //Recursive Method
    static void moveAllX(String str, int idx, int count, String newStr){

        if(idx == str.length()){
            for(int i=0; i<count; i++){
                newStr += 'x';
            }
            System.out.println("After moving all 'X' into last new String is : " + newStr);
            return;
        }

        char ch = str.charAt(idx);
        if(ch == 'x'){
            count++;
            moveAllX(str, idx+1, count, newStr);
        }else {
            newStr += ch;
            moveAllX(str, idx+1, count, newStr);
        }
    }

    public static void main(String[] args) {

        String str = "axbcxxd";
        System.out.println("Actual String : " + str);

        System.out.print("After moving 'X' into last new string is: " );
        moveX(str, 'x');

        moveAllX(str, 0, 0, "");
    }
}
