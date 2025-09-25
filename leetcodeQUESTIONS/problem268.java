package leetcodeQUESTIONS;

// PROBLEM NUMBER 268:-----

// https://leetcode.com/problems/missing-number/submissions/1637650289/

// AMAZON QUESTION

public class problem268 {
    public static void main(String[] args) {
       int[] nums ={4, 0, 2, 1};
       System.out.println(missingNumber(nums)); 
    }
   
    static int missingNumber(int[] nums){
        int i = 0;
        while(i<nums.length){
           
            if(nums[i] <nums.length && nums[i]!=nums[nums[i]]){
                swap(nums, i , nums[i]);
            }else{
                i++;
            }
        }
        // search for first missing number

        for(int index = 0; index<nums.length; index++){
            if(nums[index]!=index){
                return index;
            }
        }
                return nums.length;
            
        }

    
    static void swap(int[] nums, int x, int y){
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp; 
    }
}
