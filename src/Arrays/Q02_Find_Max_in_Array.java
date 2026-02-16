package Arrays;

public class Q02_Find_Max_in_Array {
    public static void main(String[] args) {
        int[] arr={100,45,34,8,99};
        System.out.println(max(arr));
        System.out.println(maxRange(arr,2,4));
     }
     public static int max(int[] arr){
         if(arr.length == 0){
             return -1;
         }
        int max =arr[0];
        for(int num : arr){
            if(num > max) {
                max = num;
            }
        }
        return max;
     }

     public static int maxRange(int[] arr,int start , int end){

        if(end > start){
             return -1;
        }

        if(arr.length == 0){
            return -1;
        }

        int max = arr[start];
        for(int i=start;i<=end;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
     }
}
