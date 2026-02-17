package Arrays;

public class Q12_Calculate_Sum_and_Avarage {
    public static void main(String[] args) {
        int[] arr = {2,4,56,7,83,2};
        findSumAndAvarage(arr);
    }

    static void findSumAndAvarage(int[] arr){
        int sum =0;
        double average = 0;

        for(int element:arr){
            sum = sum +element;
        }

        average = sum / arr.length;

        System.out.println("Sum of Element :"+sum+" || Average :"+average);
    }


}
