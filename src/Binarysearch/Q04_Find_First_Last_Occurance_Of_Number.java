package Binarysearch;

import java.util.Arrays;

public class Q04_Find_First_Last_Occurance_Of_Number {
    public static void main(String[] args){
        int[] arr ={5,7,7,7,8,8,10};
        int target = 7;
        int[] index = new int[2];
        index[0] = search(arr, target , true );
        index[1] = search(arr, target , false );

        System.out.println(Arrays.toString(index));
//        System.out.println("Frequency of :"+target+" :"+);
    }

    public static int search(int[] arr , int target , boolean findStartIndex){

        int start =0;
        int end = arr.length-1;
        int ans = -1;
        while(start <= end ){
            int mid = start +(end - start)/2;

            if(target < arr[mid]){
                end =mid-1;
            }
            else if(target > arr[mid]){
                start = mid +1;
            }
            else {
                ans = mid ;
                if(findStartIndex){
                    end = mid -1;
                }
                else {
                    start = mid + 1;
                }
            }

        }
        return ans;
    }
}
