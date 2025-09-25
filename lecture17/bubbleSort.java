package lecture17;

import java.util.Arrays;

public class bubbleSort {
    public static void main(String[] args) {
        int[] nums={1, 2, 3, 4, 5};
        
        bubbleSort(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void bubbleSort(int[] nums){

        boolean swapped ;
        // run the steps n-1 times


        for(int i =0; i<nums.length; i++){
            swapped = false;
            // for each step, max item will come at the end

            for(int j =1; j<=nums.length-i-1; j++){
                if(nums[j]<nums[j-1]){
                    swap(nums, j, j-1);
                    swapped = true;
                }
            }
            if(swapped==false){
             break;
            }

        }
    }

    static void swap(int[] nums, int x, int y){
            int temp =nums[x];
            nums[x]= nums[y];
            nums[y]=temp;
}
}

