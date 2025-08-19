package strings;
// race a car -> true (if we removed e or a it become palidrome)
// abccdba -> true if we removed d
// "", "a" , "aba" -> true already palidrome
// "abcdefdba" -> false


public class AlmostPalidrome {

    public static boolean isAlmostPalidrome(String str) {
        String input = str.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        int start = 0, end = input.length()-1;
        int count = 0;
        while(start<=end) {
            if(input.charAt(start)!=input.charAt(end)) {
                count++;
                if(count > 1){
                    return false;
                }
            }

            start++;
            end--;
        }
        return true;
    }




    public static boolean isAlmostPalindrome2(String str) {
        String input = str.replaceAll("[^A-Za-z0-9]", "");
        int start = 0 , end = input.length()-1;
        return palindromeHelper(input, start, end);
    }

    public static boolean palindromeHelper(String input, int start, int end) {

        while(start < end){
            if(input.charAt(start)!=input.charAt(end)) {
                return palindromeHelper(input, start+1, end) || palindromeHelper(input, start, end-1);
            }
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "race a car ";
        System.out.println(isAlmostPalidrome(str));
        System.out.println(isAlmostPalindrome2(str));
    }
}

