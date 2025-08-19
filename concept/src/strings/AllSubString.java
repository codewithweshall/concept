package strings;
// input -> abc (subString Contiguous.)
// output -> a, ab, abc, b , bc, c

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class AllSubString {

    public static void allSubStringPrint(String input ){
        // Time complexity :
        // 0 to n-1 , i+1 to n O(j-1 for substring part ) total is O(n^3)

        for(int i = 0; i < input.length(); i++){
            for(int j = i+1; j <= input.length(); j++){
                System.out.println(input.substring(i, j));
            }
        }
    }


    public static Set<String> allSubString(String input){
        System.out.println("Get All Sub String by hashSet");
           Set<String> set = new HashSet<>();

        for(int i = 0; i < input.length(); i++){
            for(int j = i+1; j <= input.length(); j++){
                set.add(input.substring(i, j));
            }
        }
        return set;
    }


    public static  void allSubStringPrintByStrBuilder(String input){

        for(int i = 0; i < input.length(); i++){
            StringBuilder strBuilder = new StringBuilder();
            for(int j = i; j < input.length(); j++){
                strBuilder.append(input.charAt(j));
                System.out.println(strBuilder);
            }
        }

    }


    public static void main(String[] args) throws InterruptedException {
        String input = "abc";
        allSubStringPrint(input);
       Set<String> set =  allSubString(input);

       for(String s : set){
           System.out.println(s);
       }
        System.out.println("Count of allSubString " + set.size());

       // With above approach we are using subString which will copies charaters and create new String
        // Use a StringBuilder once per outer loop.


        System.out.println("AllSubString by Str Builder");
        allSubStringPrintByStrBuilder(input);



        for(int i = 0 ; i < 10 ; i++){
            CustomThread customThread = new CustomThread("abc");
            customThread.start();
            customThread.join();
        }

    }

}

