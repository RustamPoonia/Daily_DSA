package Arrays;

public class Q05_Find_Last_Occurance {

    public static void main(String[] args) {
        int[] arr = {3,2,5,78,5,45,3,3,9};
        int target = 3;
        System.out.println(lastOccurance(arr,target));
    }
    public static int lastOccurance(int[] arr , int target){
        int end = arr.length-1;

        for(int i = end; i>=0; i--){
            if(target == arr[i]){
                return i;
            }
        }
        return -1;
    }
}
