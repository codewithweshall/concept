package search;

// input 1, 3, 3, 5, 5, 5, 8, 9
// target = 5
// output = 3, 5

// input 1, 2, 3, 4, 5, 6
// target = 4
// output = 3, 3

// input 1,2, 3, 4
// targte = 11
// output = -1, -1

// input empty
// output = -1 -1

import java.util.Arrays;

public class RangeSearch {


    public static int[] findRange(int[] arr, int low, int high, int k) {
        int firstIndex = binarySearch(arr, low, high, k);
        if (firstIndex == -1) {
            return new int[]{-1, -1};
        }
        int startPosition = firstIndex;
        int endPosition = firstIndex;
        int temp1 = firstIndex, temp2 = firstIndex;
        while (startPosition !=-1){
        temp1 = startPosition;
        startPosition = binarySearch(arr, 0,startPosition -1  , k);
        }
        while (endPosition !=-1){
            temp2 = endPosition;
            endPosition = binarySearch(arr, endPosition+1, arr.length, k);
        }
       return new int[]{temp1, temp2};

    }


    public static int binarySearch(int[] arr, int low, int high, int target ) {

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) {
                return mid;
            }else if (arr[mid] < target) {
                low = mid + 1;
            }else{
                high = mid - 1;
            }
        }
        return -1;
    }






   public static int[] binarySearchBruteForce(int[] arr, int start, int end, int target){
      int[] result = new int[2];
       while(start <= end){
           int mid  = start + (end-start)/2;
           if(arr[mid] == target){
               int left = mid -1;
               int right = mid + 1;
               result= new int[]{mid,mid};
              while(left>=0 && right<arr.length){
                 if(arr[left] == target){
                     result[0] = left;
                 }
                 if(arr[right] == target){
                     result[1] = right;
                 }
                  left--;
                 right++;
              }
              return result;
           }
           else if(arr[mid] < target){
               start = mid + 1;
           }else{
               end = mid - 1;
           }
       }
       return new int[]{-1,-1};
   }



    public static void main(String[] args) {
        int[] input = {1, 3, 3, 5, 5, 5, 8, 9};
        int target = 5 ;
        System.out.println(Arrays.toString(binarySearchBruteForce(input,0 , input.length-1, target )));
        System.out.println(Arrays.toString(findRange(input,0 , input.length-1, target )));
    }

}
