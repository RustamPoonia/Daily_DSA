package Arrays;

import java.util.Arrays;

public class Q14_Frequency_Of_Each_Element_In_Array {
    public static void main(String[] args){
        int[] arr ={1,2,2,3,3,4,5,5};
        findFrequency(arr);
    }

    public static void findFrequency(int[] arr){
        Arrays.sort(arr);
        if(arr.length == 0){
            System.out.println("Array length is 0");
            return;
        }
        for(int i =0 ; i<arr.length ; i++){
            if(i == 0 || arr[i] < arr[i-1]){

            }


        }
    }
}

