package Sorting;

import java.util.Arrays;

public class Bubble_Sort_String {
        public static void main(String[] args) {
            String[] arr = {"Ram", "Rahul","Aman"};
            sort(arr);
            System.out.println(Arrays.toString(arr));
        }
        public static void sort(String[] arr){
            String temp;
            for(int i=0;i<=arr.length-1;i++)
            {
                for(int j=0;j<arr.length-1-i; j++){
                    if(arr[j].compareTo(arr[j+1]) > 0){
                        temp = arr[j];
                        arr[j] = arr[j+1];
                        arr[j+1] = temp;
                    }
                }
            }
        }
}

