package strings;

import java.util.Locale;

public class IsSentenceIsPalidrome {

    public static boolean isPalindrome(String str) {
        // replace Not AN
        String input = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase(Locale.ROOT);
        return isPalidromeHelper(input);

    }

    public static boolean isPalidromeHelper(String str) {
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
        String str = "a man , a plan a canal: Panama ";
        System.out.println(isPalindrome(str));
    }
}
