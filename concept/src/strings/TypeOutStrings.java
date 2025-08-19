package strings;

// input s = a#c t = b#c
// output = true

// # will delete previous charater s = c , t = c , s==t = true
// s= x#y#z# t = f# , s = "", t = "" s ==t = true

import java.util.Arrays;
import java.util.Objects;
import java.util.Stack;

public class TypeOutStrings {


    public static boolean isTypeOutString(String s , String t){
        Stack<Character> stackS = new Stack<>();
        Stack<Character> stackT = new Stack<>();
        for(char c : s.toCharArray()){
            if( c!='#'){
                stackS.push(c);
            }else if(!stackS.isEmpty()) {
                stackS.pop();
            }
        }
        for(char c : t.toCharArray()){
            if( c!='#'){
                stackT.push(c);
            }else if(!stackT.isEmpty()) {
                stackT.pop();
            }
        }
       return stackT.equals(stackS);
    }

    public static boolean isTypeOutString1(String s, String t){
        int i = s.length() - 1, j = t.length() - 1;

        while (i >= 0 || j >= 0) {
            int backS = 0;
            while (i >= 0) {
                if (s.charAt(i) == '#') {
                    backS++;
                    i--;
                } else if (backS > 0) {
                    backS--;
                    i--;
                } else {
                    break;
                }
            }

            int backT = 0;
            while (j >= 0) {
                if (t.charAt(j) == '#') {
                    backT++;
                    j--;
                } else if (backT > 0) {
                    backT--;
                    j--;
                } else {
                    break;
                }
            }

            if (i >= 0 && j >= 0) {
                if (s.charAt(i) != t.charAt(j)) {
                    return false;
                }
            } else if (i >= 0 || j >= 0) {
                return false;
            }
            i--;
            j--;
        }

        return true;
    }


    public static void main(String[] args) {
        String s = "a##z";
        String t = "b#z";
        System.out.println(isTypeOutString(s,t));
        System.out.println(isTypeOutString1(s,t));

    }
}
