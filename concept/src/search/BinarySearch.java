package search;

public class BinarySearch {

    public static int findIndex(int[] arr , int start , int end, int k) {


        while (start <= end) {
            int mid = start + (end - start)/2;
            if(arr[mid] == k)
                return mid;
            else if(arr[mid] < k){
                start = mid + 1;
            }  else{
                end = mid - 1;
            }
        }
       return -1;
    }


    public static int findIndex1(int[] arr, int start , int end  , int k) {

        if(start <= end){
            int mid = start + (end - start)/2;
            if(arr[mid] == k)
                return mid;
            else if(arr[mid] < k){
               return findIndex(arr, mid + 1, end, k);
            }else{
                return findIndex(arr, start, mid -1 , k);
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4,5,5,  8 , 8,9, 12, 15};
        int k = 5;
        System.out.println(findIndex(arr, 0, arr.length - 1, k));
        System.out.println(findIndex1(arr, 0, arr.length - 1, k));
    }


}
