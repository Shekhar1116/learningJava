package lecture18;

import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args) {
        int [] nums = { 4, 5, 1, 2, 3};
        selectionSort(nums);
       System.out.println(Arrays.toString(nums));
    }
    static void selectionSort(int[] nums){
   for(int i = 0; i<nums.length-1; i++){
      int last = nums.length - i -1;
      int maxIndex = max(nums , 0 ,last);
      swap(nums, maxIndex, last);
   }   
 }
    static void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }

    static int max(int[] nums, int start, int end){
        int max = 0;
        for(int i = 0; i<= end; i++ ){
            if(nums[max]<nums[i]){
               max = i;
            }
        }
            return max;
    }
}
