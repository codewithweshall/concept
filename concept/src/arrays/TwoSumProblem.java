package arrays;

// input [1,3, 7, 9, 2] target = 11
// output [3, 4]


import java.util.Arrays;
import java.util.HashMap;

public class TwoSumProblem {


    public static int[] twoSum(int[] numbers, int target) {
// Time: O(N^2) Space: O(1)
        for(int i = 0; i < numbers.length; i++){
            if(target <= numbers[i]){
                continue;
            }
            int diff =  target- numbers[i];
            for(int j = i + 1; j < numbers.length; j++){
                if(diff == numbers[j]){
                    return new int []{i, j};
                }
            }

        }
        return null;
    }


    public static int[] twoSum1(int[] numbers, int target) {
        //Time: O(N) Space: O(N)
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0 ; i < numbers.length ; i++){
            if(target <= numbers[i]) continue;

            int diff = target - numbers[i];
            if(map.containsKey(diff)){
                return new int[] {map.get(diff), i};
            }else{
                map.put(numbers[i], i);
            }


        }
        return null;
    }

    public static void main(String[] args) {
        int[] arr = {11, 12, 1,3, 7, 9, 2};
        int target = 11;
        System.out.println(Arrays.toString(twoSum(arr,target)));
        System.out.println(Arrays.toString(twoSum1(arr,target)));

    }
}
