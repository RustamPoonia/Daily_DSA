package Arrays;

import java.util.Arrays;

public class Q13_Copy_Array_To_Another {
    public static void main(String[] args) {
        int[] arr ={1,3,4,65,8,9,8};
        copyOneArrayToAnother(arr);
    }

    public static void copyOneArrayToAnother(int[] arr){
        int[] arr1 = new int[arr.length];

        for(int i = 0 ;i<arr.length ;i++){
            arr1[i] = arr[i];
        }
        System.out.println(Arrays.toString(arr1));


    }
}
