package recursion;
// input 5, 3, 1, 6, 4, 2 k =2
// output 5

// input 2 , 3, 1, 2, 4, 2 k =4
// output 2


import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.TreeSet;

public class KthLargetElements {


    public static int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }

    public static int findKthLargest2(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        // max heap
        for(int num : nums) {
            pq.offer(num);
        }
        for(int i = 0; i < k-1; i++) {
            pq.poll();
        }
        return pq.peek();
    }

    public static int findKthLargestForDupElement(int[] nums, int k) {
        TreeSet<Integer> set = new TreeSet<>(Comparator.reverseOrder());
        for(int num : nums) {
            set.add(num);
        }
        for(int i = 0; i < k-1; i++) {
            set.pollFirst();
        }
        return set.first();
    }

    public static int findKthLargetByQuickSelect(int [] nums, int k) {
       return quickSelectHelper(nums, 0, nums.length-1, k-1);
    }


    public static int quickSelectHelper(int[] nums, int low, int high, int k) {
        int partitionIndex = getPartionIndex(nums, low, high);
        if(low <= high){
            if(partitionIndex == k ) return nums[partitionIndex];

            else if (partitionIndex > k){
                return quickSelectHelper(nums, low, partitionIndex-1, k);
            }else{
                return quickSelectHelper(nums, partitionIndex+1, high, k);
            }
        }
        return -1;
    }

    public static int getPartionIndex(int[] nums,  int low, int high) {
        int pivot = nums[high];
        int partitionIndex = low;
        for(int i = low; i < high; i++) {
            if(nums[i] > pivot) {
                swap(nums, partitionIndex, i);
                partitionIndex++;
            }
        }
        swap(nums, partitionIndex, high);
        return partitionIndex;

//        int i = low, j = low;
//       while( j< high) {
//           if(nums[j] > pivot) {
//               swap(nums, i, j);
//               i++;
//           }
//            j++;
//       }
//       swap(nums, i , high);
//       return i;
    }



    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
       int[] input = {5, 3, 1, 6, 4, 2};
       int k = 2;
        System.out.println(findKthLargest(new int[]{5, 3, 1, 6, 4, 2}, k));
        System.out.println(findKthLargest2(new int[]{5, 3, 1, 6, 4, 2}, k));
        System.out.println(findKthLargestForDupElement(new int[]{5, 3, 1, 6, 4, 2}, k));
        System.out.println(findKthLargetByQuickSelect(new int[]{5, 3, 1, 6, 4, 2}, k));
    }
}
