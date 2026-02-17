package Arrays.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Q01_Find_Duplicates_in_array {
    public static void main(String[] args) {
        int[] arr ={1,1,2,3,3,4,4};

        findDuplicates(arr);
    }

    private static void findDuplicates(int[] arr) {
        Set set = new HashSet();
        Arrays.sort(arr);
        for(int i =0 ;i< arr.length;i++){
            if(arr[i] == arr[i-1]){
                set.add(arr[i]);
            }
        }
        System.out.println("Duplicate elements are :"+set);
    }
}
