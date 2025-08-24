package Binarysearch;

public class Q01_Search_Element_in_Array {
    public static void main(String[] args) {
        int[] arr = {1,4,5,7,10,11,45,78};
        int target  = -1;
        System.out.println(search(arr,target));
    }
    public static int search(int[] arr,int target){
        int start =0;
        int end = arr.length-1;

        while (start <= end){
           int mid = start +(end - start)/2;

           if(target < arr[mid]){
                end = mid -1;
           } else if (target > arr[mid]) {
               start = mid+1;
           } else if (target == arr[mid]) {
               return mid;
           }
        }
        return  -1;
    }
}
