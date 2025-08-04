package Arrays;

import java.util.Arrays;

public class Basic_Arrays {

    public static void main(String[] args){
        int[] arr ={1,2,3,4,5,6};
        int[][] arr1={{1,2,3},{3,5,6,},{1,2,3}};

        System.out.println(Arrays.toString(arr));

        for(int i=0;i<arr1.length;i++){
            System.out.println(Arrays.toString(arr1[i]));
        }
    }
}
