package Sorting.Selection_Sort;

import java.util.Arrays;

public class Selection_Sort_Integer {
    public static void main(String[] args) {
        int[] arr = {2,90,43,67,9};
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void sort(int[] arr){

        int temp = 0;
        int length = arr.length-1;

        int index = 0;
        for(int i = 0;i<=length;i++){
            int largest = 0;
            for(int j = 0; j<=length-i;j++){
                if(arr[j] > largest){
                    largest = arr[j];
                    index = j;
                }
            }
            temp = arr[index];
            arr[index] = arr[length - i];
            arr[length-i] = temp;
        }
    }
}
