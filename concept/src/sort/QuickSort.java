package sort;

import java.util.Arrays;

public class QuickSort {


    public static void quickSort(int[] input) {
        quickSortHelper(input, 0, input.length-1);
    }

    private static void quickSortHelper(int[] input, int start, int end) {
        if (start <= end) {
            int partition = getPartition(input, start, end);

           quickSortHelper(input, start, partition-1);
           quickSortHelper(input,partition+1 , end);
        }
    }

    public static int getPartition(int[] input, int start, int end) {
        int pivot = input[end];
        int partitionIndex = start;
        for (int i = start; i < end; i++) {
            if (input[i] < pivot) {
                swap(input, i, partitionIndex);
                partitionIndex++;
            }
        }
        swap(input, partitionIndex, end);
        return partitionIndex;

//        int i = start;
//        int j = start;
//        while (j < end) {
//            if(input[j] <= pivot) {
//                swap(input, i, j);
//                i++;
//            }
//            j++;
//
//        }
//        swap(input, i, end);
//        return i;
    }


    public static void swap(int[] input, int i, int j) {
        int temp = input[i];
        input[i] = input[j];
        input[j] = temp;
    }

    public static void main(String[] args) {
        int[] input = {5, 3, 1, 6, 4, 2};
        quickSort(input);
        System.out.println(Arrays.toString(input));

    }
}
