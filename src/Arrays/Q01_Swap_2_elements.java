package Arrays;

import java.util.Arrays;

public class Q01_Swap_2_elements {
    public static void main(String[] args) {
        int[] arr={1,6,3,15,75};
        swap(arr,2,4);
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int[] arr , int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
