package strings;

import java.util.stream.IntStream;

public class IsPalindromes {



    public static boolean isPalindrome(String str) {
        String reversed = new StringBuffer(str).reverse().toString();
        return str.equals(reversed);
    }

    public static boolean isPalindrome1(String str) {
      return  IntStream.range(0, str.length()/2).allMatch(i -> str.charAt(i)== str.charAt(str.length()-i-1));
    }
    public static boolean isPalindrome2(String str) {
        int start = 0, end = str.length()-1;
        while(start < end ) {
            if(str.charAt(start)!=str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
    String input = "aba";
        System.out.println(isPalindrome(input));
        System.out.println(isPalindrome1(input));
        System.out.println(isPalindrome2(input));
    }
}
