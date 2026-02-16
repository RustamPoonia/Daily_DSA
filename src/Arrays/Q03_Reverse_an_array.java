package Arrays;

import java.util.Arrays;

public class Q03_Reverse_an_array {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void reverse(int[] arr){
        int end = arr.length -1;
        for(int i=0;i<=end/2;i++){
           int temp =  arr[i];
           arr[i]= arr[end -i];
           arr[end-i] = temp;
        }
    }
}
