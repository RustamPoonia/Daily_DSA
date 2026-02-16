package Arrays;

public class Q11_Count_Even_and_Odd_Number {
    public static void main(String[] args) {
        int[] arr = {1,2,5,76,24,5,9};
        countEvenAndOddInArray(arr);
    }

    static void countEvenAndOddInArray(int[] arr){
        int evenCount = 0;
        int oddCount =0;
        if(arr.length == 0){
            System.out.println("Invalid array");
        }
        int end = arr.length-1;

        for(int element: arr){
            if(element % 2 == 0){
                evenCount +=1;
            }
            else {
                oddCount +=1;
            }
        }
        System.out.println("Even count :"+evenCount+" || OddCount :"+oddCount);
    }

}
