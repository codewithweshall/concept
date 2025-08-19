package recursion;

import java.util.Arrays;
import java.util.PriorityQueue;

public class KthSmallestElement {

    public static int findKthSmallest(int[] input, int k) {
        if (input.length == 0 || k <= 0) {
            return -1;
        }
        Arrays.sort(input);
        return input[k-1];
    }


    public static int findKthSmallest2(int[] input, int k) {
        if (input.length == 0 || k <= 0) {
            return -1;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // min heap
        for(int i: input){
            pq.offer(i);
        }
        for(int i = 0 ; i < k-1 ; i++){
            pq.poll();
        }
        return pq.peek();
    }


    public static int findKthSmallestQuickSelect (int[] input, int k) {

        return quickSelect(input, 0, input.length - 1, k);
    }

    public static int quickSelect(int[] input,int left , int right  , int k) {
        int partition = getPartition(input, left, right);
        if(partition == k){
            return input[partition];
        }
        else if(partition < k){
          return   quickSelect(input, partition + 1, right, k);
        }else{
         return    quickSelect(input, left, partition - 1, k);
        }

    }



    public static int getPartition(int[] input, int left, int right) {
        int pivot = input[right];
        int pivotIndex = left;
        for(int i = left ; i < right ; i++){
            if(input[i] < pivot){
                swap(input, i , pivotIndex);
                pivotIndex++;
            }
        }
        swap(input, pivotIndex, right);
        return pivotIndex;
    }

    public static void swap(int[] input, int i, int j) {
        int temp = input[i];
        input[i] = input[j];
        input[j] = temp;
    }


    public static void main(String[] args) {
        int[] input = {5, 3, 1, 6, 4, 2};
        int k = 3;
        System.out.println(findKthSmallest(input, k));
        System.out.println(findKthSmallest2(input, k));
    }


}
