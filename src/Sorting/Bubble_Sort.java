package Sorting;

import java.util.Arrays;

public class Bubble_Sort {
    public static void main(String[] args){
        int[] arr ={1,9,30,32,34,21};
        System.out.println(Arrays.toString(arr));
        sort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void sort(int[] arr){
       int temp ;
       int flag =0;
        for(int i = 0;i<arr.length-1 ;i++){
            for(int j =0 ; j<arr.length-1-i ;j++){
                if(arr[j] > arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = 1;
                }
            }
            if(flag == 0){
                break;
            }
        }
    }
}
