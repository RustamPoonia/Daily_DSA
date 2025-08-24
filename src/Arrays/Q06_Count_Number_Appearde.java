package Arrays;

public class Q06_Count_Number_Appearde {
    public static void main(String[] args) {
        int[] arr = {4,4,7,2,3,4,23,6,34,4};
        int element = 4;
        System.out.println("The number {"+element +"} appeared :"+countNumberApperaed(arr,element)+" times");
    }

    public static int countNumberApperaed(int[] arr,int element)
    {
        int count = 0;
        for(int i = 0; i<=arr.length-1;i++){
            if(arr[i] == element){
                count ++;
            }
        }
        return count;
    }
}
