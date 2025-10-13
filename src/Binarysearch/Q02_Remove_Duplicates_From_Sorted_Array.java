package Binarysearch;

import java.util.Arrays;

public class Q02_Remove_Duplicates_From_Sorted_Array {

    public static int removeDuplicates(int[] arr){
        int rd=0;

        for(int i=1;i<arr.length;i++){
            if(arr[rd] != arr[i]){
                rd++;
                arr[rd] =arr[i];
            }
        }
        return rd+1;
    }
    public static void main(String[] args){
        int[] arr = {1,1,1,2,2,3,4,4,5,5};
        System.out.println(Arrays.toString(arr));

        int rd = removeDuplicates(arr);

        System.out.print("[");
        for(int i=0;i<rd;i++) {
            System.out.print(arr[i] +",");
        }
        System.out.print("]");
    }
}
