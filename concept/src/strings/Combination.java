package strings;

public class Combination {

    public static void combination(String input , int index, String current){
        if(index == input.length()){
            System.out.println(current);
            return;
        }
        // Include current char
        combination(input, index +1, current + input.charAt(index));
        // exclude current char
        combination(input, index +1, current);
    }


    public static void combination(String input, int index){
        System.out.println("Find combination by reused String builder.");
        // Instead of creating new String everytime
        // we can used String builder
        combinationHelper(input, index, new StringBuilder());
    }

    public static void combinationHelper(String input, int index, StringBuilder current){
        if(index == input.length()){
            System.out.println(current.toString());
            return;
        }

        current.append(input.charAt(index));
        combinationHelper(input, index +1, current);
        current.deleteCharAt(current.length()-1);
        combinationHelper(input, index +1, current);
    }



    public static void combinationByBit(String input){
        System.out.println("Find combination by bit builder.");
        int n = input.length();
        int total = 1 <<n ;
        for(int i =0; i<total; i++){
            StringBuilder stringBuilder = new StringBuilder();
            for(int j =0; j<n; j++){
                if((i & (1 << j )) != 0){
                    stringBuilder.append(input.charAt(j));
                }
            }
            System.out.println(stringBuilder.toString());
        }
    }


    public static void main(String[] args) {
        String input = "ABC";
        combination(input, 0, "");
        combination(input , 0);
        combinationByBit(input);

    }
}
