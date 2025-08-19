package strings;

// input: abccabb
// output: 3 -> (abc, cab) cc is repeated and then bb is repeating.

//  substring and subSequence
// abcbbd -> subString = abc subSequence(contingous subString)= abcd

// examples ->
/*

1) "abccabb" = 3 (abc, cab)
2) "ccccccc" = 1 (c)
3) "" = 0
4) "abcbda" = 4 (abc, cbda-> this is longest )

*/


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubStringWithoutRepeating {


    public static int lengthOfLongestSubstring1(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, right = 0, maxLength = 0;

        while (right < s.length()) {
            char ch = s.charAt(right);
            if (!set.contains(ch)) {
                set.add(ch);
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            } else {
                set.remove(s.charAt(left));
                left++;
            }
        }
        return maxLength;
    }

    public static int lengthOfLongestSubstring(String s) {
        if(s.length()<=1) return s.length();
        int longest = 0;
        for(int i = 0; i < s.length(); i++) {
            for(int j = i+1; j <= s.length(); j++) {
                if(allUnique(s, i, j )){
                    longest =Math.max(longest,j-i);
                }
            }

        }
        return longest;
    }

    public static boolean allUnique(String s, int start, int end) {
        boolean[] chars = new boolean[128];
        for(int i = start; i < end; i++) {
            if(chars[s.charAt(i)]){ return false; }

            chars[s.charAt(i)] = true;
        }
        return true;
    }


    public static int lengthOfLongestSubstring2(String s) {
        int longest = 0, left = 0;
        Map<Character, Integer> map = new HashMap<>();
        for(int right = 0; right < s.length(); right++) {
            char currentChar =  s.charAt(right);
            if( left < map.getOrDefault(currentChar, 0)) {
                left= map.get(currentChar) + 1;
            }
            map.put(s.charAt(right), right);
            longest = Math.max(longest, right - left + 1);
        }
        return longest;
    }


    public static void main(String[] args) {
        String str = "abcbda";
        System.out.println(lengthOfLongestSubstring(str));
        System.out.println(lengthOfLongestSubstring1(str));
        System.out.println(lengthOfLongestSubstring2(str));
    }
}
