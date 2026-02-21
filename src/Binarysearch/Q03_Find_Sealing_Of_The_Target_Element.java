package Binarysearch;

public class Q03_Find_Sealing_Of_The_Target_Element {
    public static void main(String[] arg){
        int[] arr = {1,2,4,5,6,8};
        int target =7;
        System.out.println(sealing(arr , target));

    }
    public static int sealing(int[] arr , int target ){
        int start=0;
        int end = arr.length-1;
        if(target > arr[end] ){
            return -1;
        }

        while (start < end){
            int  mid = start +(end - start)/2;

            if(target < arr[mid] ){
                end =mid;
            }
            if (target > arr[mid]) {
                start = mid +1;
            }
            else if(target == mid){
                return mid;
            }
        }
        return end;
    }
}
