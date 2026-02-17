package Arrays;

import java.util.LinkedList;

public class Q15_Print_Element_At_Even_Odd_Position {
    public static void main(String[] args) {
        int[] arr ={1,2,3,4,5,6,7};

        for(int i =0 ; i < arr.length ;i++){
            if(arr[i] % 2 == 0){
                System.out.println("Even elements are :"+arr[i]);
            }
            else {
                System.out.println("Odd Elements are :"+arr[i]);
            }
        }

    }
}
