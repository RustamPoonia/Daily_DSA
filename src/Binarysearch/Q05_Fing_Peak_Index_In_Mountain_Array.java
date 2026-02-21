package Binarysearch;

public class Q05_Fing_Peak_Index_In_Mountain_Array {
    public static void main(String[] args){
        int[] arr ={1,2,3,6,7,5,4,2};

        System.out.println(peakElement(arr));

    }

    public static int peakElement(int[] arr){
        int start = 0;
        int end = arr.length-1;

        int mid = -1;
        while(start < end){
             mid = start +(end - start )/2;

//             if(start == end){
//                 return start;
//             }

            if(arr[mid] < arr[mid+1]){
                start = mid +1;
            }
//            if it contain dulicate elements , we also have duplicate check ....
            else if(arr[mid] > arr[mid+1]){
                end = mid;
            }
//            else{
//                end = mid;
//            }
        }
        return start;
    }
}
