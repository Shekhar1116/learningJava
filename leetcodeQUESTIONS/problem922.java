package leetcodeQUESTIONS;

import java.util.Arrays;

public class problem922 {
    public static void main(String[] args) {
        int[] nums = {4, 2, 5, 7};

        System.out.println(Arrays.toString(sortArrayByParityII(nums)));
    }
    static int[] sortArrayByParityII(int[] nums) {
        int start = 0;
        int end = 0;
        while(start<nums.length && end < nums.length){
            if(nums[end] % 2 == 0){
                swap(nums, start, end);
                }else{
                    start++;
                   
                }
                end ++ ;
        }
       
        return nums;
     }
     
    
    static void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
