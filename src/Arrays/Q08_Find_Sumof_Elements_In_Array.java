package Arrays;

public class Q08_Find_Sumof_Elements_In_Array {
    public static void main(String[] args) {
        int[] arr = {1,4,5,3,7,33,2};
        int sum = sum(arr);
        System.out.println("Sum od all elements :"+sum);
    }
    public static int sum(int[] arr){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum = sum  + arr[i];
        }
        return sum;
    }
}
