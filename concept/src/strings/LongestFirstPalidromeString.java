package strings;

import java.util.*;

public class LongestFirstPalidromeString {

    public static String findFirstLongestPalindrome(String text) {
        String input = text.replaceAll("[^A-Za-z0-9]", "");
        if (input == null || input.length() <=2) {
            return input;
        }
        int end = input.length();
        NavigableMap<Integer, String> map = new TreeMap<>();
        for(Character ch : input.toCharArray()) {
            int index = input.indexOf(ch);
            boolean repeated = false;
            while(index<end -1){
                index++;
                if(input.charAt(index)==ch){
                    repeated= true;
                    break;
                }

            }
            if(!repeated){
               continue;
            }

            if(index <end &&  isPalindrome(input.substring(input.indexOf(ch),index+1))){
                int length = index - input.indexOf(ch) + 1;

                // 👇 Only add if no smaller or equal key already exists
                if (map.ceilingKey(length) == null) {
                    map.put(length, input.substring(input.indexOf(ch), index + 1));
                }

            }
        }
//       Optional<String> result =  map.entrySet().stream()
//                .max(Map.Entry.comparingByKey())
//                .map(Map.Entry::getValue);
//        return result.get();
       return map.isEmpty() ? "": map.lastEntry().getValue();


    }

    public static boolean isPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;
        while(start < end) {
            if(s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }


    public static void main(String[] args) {
        String text = "fabbajccj yatra cac hhjigfgiu yaetate";
        // output igfgi
      //  String text = "abc";
     // String text = "";
       // String text = "aba";

        System.out.println(findFirstLongestPalindrome(text));
    }
}
