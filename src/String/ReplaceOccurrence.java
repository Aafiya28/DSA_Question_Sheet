package String;

public class ReplaceOccurrence {

    //Replace Occurrence of subString to spaces in the String

    static String replaceOccur(String str, String subStr){

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(str.contains(subStr)){
                ch = ' ';
            }
        }
        //----------------------------- To be continue ---------------------------
        return  str;
    }
}
