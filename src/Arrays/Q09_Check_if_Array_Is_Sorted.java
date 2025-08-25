package Arrays;

public class Q09_Check_if_Array_Is_Sorted {
    public static void main(String[] args) {
        int[] arr = {1,2,2,2,3,4,5,6,7,8,9};
        System.out.println(checkSorted(arr));
    }

    public static boolean checkSorted(int[] arr){
        int arrLength = arr.length-1;
        boolean isSorted =false;
        for(int i = 1; i<=arrLength/2;i++){
           if(arr[i]>=arr[i-1]){
                   isSorted = true;
           }
           else {
               return false;
           }
        }
        return isSorted;
    }
}
