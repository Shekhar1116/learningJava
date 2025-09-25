package lecture19;

import java.util.Arrays;

public class insertionSort {
    public static void main(String[] args) {
       int[] nums = {5, 3, 4, 1, 2}; 
        insertSort(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void insertSort(int[] nums){
        for(int i = 0; i<nums.length-1; i++){
            for(int j = i+1; j>0; j--){
                if(nums[j]<nums[j-1]){
                    swap(nums, j, j-1);
                }else{
                    break;
                }
                
            }       
         }
    }
    static void swap(int[] nums , int i , int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
