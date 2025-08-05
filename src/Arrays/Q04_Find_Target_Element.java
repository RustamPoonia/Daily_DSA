package Arrays;

public class Q04_Find_Target_Element {
        public static void main(String[] args)
        {
            int[] arr={1,2,3,4,5};
            int target =2;
            System.out.println(findTarget(arr,target));
        }
        public static int findTarget(int[] arr,int target){
            if(arr.length ==0){
                return  -1;
            }
            for(int num:arr){

                if(num == target){
                    return num;
                }
            }
            return -1;
        }
}
