package arrays;
// 1, 3, 7, 9, 2, 4
// output -> 16 -> 7+ 9

import java.util.Arrays;
import java.util.stream.IntStream;

public class TwoContiguousGreaterSum {

    public static int findTwoContiguousSum(int[] numbers) {
        int maxSum = Integer.MIN_VALUE;
        int left = 0, right = 1;
        int currentSum = 0;
        while(right < numbers.length) {
            currentSum = numbers[left] + numbers[right];
            if(currentSum > maxSum) {
                maxSum = currentSum;
            }
            left++;
            right++;
        }


        return maxSum;
    }

    public  static int findTwoContiguousSum2(int[] numbers) {

       return IntStream.range(0, numbers.length-1).parallel().map(i-> numbers[i] + numbers[i+1]).max().orElseThrow();
    }

    public static void main(String[] args) {
        int[] numbers = {1, 3, 7, 9, 2, 4};
        System.out.println(findTwoContiguousSum(numbers));
        System.out.println(findTwoContiguousSum2(numbers));
    }

}
