package leetcodeQUESTIONS;

// PROBLEM NUMBER 645:-----

//https://leetcode.com/problems/set-mismatch/


import java.util.Arrays;

public class problem645 {
    public static void main(String[] args) {
       int[] nums = {1, 2, 2, 4}; 
       System.out.println(Arrays.toString(findErrorNUms(nums)));
    }
    static int[] findErrorNUms(int[] nums){
        int i = 0;
        
        while(i<nums.length){
            int correct = nums[i]-1;
            if(nums[i] != nums[correct]){
                swap(nums, i, correct);
            }else{
                i++;
            }
        }

        for(int index = 0; index<nums.length; index++){
            if(nums[index] != index+1){
                return new int[]{nums[index], index+1};
            }
        }
        return new int[]{-1, -1};
    }
    static void swap(int[] nums, int x, int y){
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
    

}