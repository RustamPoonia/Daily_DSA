package Arrays;

public class Q07_Find_Second_Largest {
    public static void main(String[] args) {
        int[] arr = {67,67,67,68,68};
        System.out.println(secondLargest(arr));
    }

    public static int secondLargest(int[] arr){
      int largest = arr[1];
      int secondLarget = 0;
        for(int num:arr){
            if(num > largest){
                secondLarget  = largest;
                largest = num;
            }
            if(num < largest && num > secondLarget){
                secondLarget = num;
            }
        }
      return secondLarget;
    }
}
