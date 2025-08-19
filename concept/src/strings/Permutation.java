package strings;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Permutation {

    public static void permuation(String input, int l ){
        // Base condition
        if(l == input.length() -1 )
        {
            System.out.println(input);
        }
        for(int i = l; i <= input.length() -1 ; i++){
            input =  swap(input, l , i);
            permuation(input, l+1);
            input = swap(input, l , i);
        }


    }


    public static Set permuationInOrder(char[] input, int l ){
        // Base condition
        TreeSet<String> set = new TreeSet<String>();
        permutationHelper(set, input, l);
        return set;

    }

    private static void permutationHelper(Set set, char[] input, int l) {
        StringBuilder stringBuilder = new StringBuilder();
        if(l == input.length-1)
        {
            for(char c : input){
                stringBuilder.append(c);
            }
           set.add(stringBuilder);
            return;
        }
        for(int i = l; i <= input.length-1; i++){
            input =  swap(input, l , i);
            permutationHelper(set, input, l +1);
            input = swap(input, l , i);
        }
    }
    public static char[] swap(char[] charInput, int l , int r){
        char temp =  charInput[l];
        charInput[l] = charInput[r];
        charInput[r] = temp;
        return charInput;
    }


    public static String swap(String input, int l , int r){
        char[] charInput = input.toCharArray();
        char temp =  charInput[l];
        charInput[l] = charInput[r];
        charInput[r] = temp;
        return String.valueOf(charInput);
    }


    public static void main(String[] args) {
        String input = "AAB";
        permuation(input,0);

        System.out.println("In order: ");
        Set set = permuationInOrder(input.toCharArray(),0);
        set.forEach(System.out::println);
    }
}
