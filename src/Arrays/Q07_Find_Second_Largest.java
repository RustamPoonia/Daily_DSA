package Arrays;

public class Q07_Find_Second_Largest {
    public static void main(String[] args) {
        int[] arr = {107,2,5,60,8,24,6};
        System.out.println(secondLargest(arr));
    }

    public static int secondLargest(int[] arr){
      int largest = arr[1];
      int secondLarget = 0;

      for(int i =1;i<= arr.length-1;i++){

          if(arr[i] > largest){
              secondLarget  = largest;
              largest = arr[i];
          }
          if(arr[arr.length-1] > secondLarget && arr[arr.length-1] < largest){
              secondLarget = arr[arr.length-1];
          }
      }
      return secondLarget;
    }
}
