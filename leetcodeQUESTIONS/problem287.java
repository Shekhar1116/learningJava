package leetcodeQUESTIONS;

// PROBLEM NUMBER 287:-----

//https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/description/


// AMAZON QUEUTSION

public class problem287 {
    public static void main(String[] args) {
        int[] nums = {1, 1, 1};
        System.out.println(findDuplicate(nums));
    }
   static int findDuplicate(int[] nums) {
        int i = 0;
        int ans = 0;
        while(i<nums.length){
           int correct = nums[i] - 1;
           if(nums[i] != nums[correct]){
            swap(nums , i , correct);
           }else{
            i++;
           }
        }
        for(int index = 0; index<nums.length; index++){
            if(nums[index]!=index+1){
               ans = nums[index];
            }
        }
        return ans;
    }
    static void swap(int[] nums, int x, int y){
        int temp = nums[x];
        nums[x] = nums[y];
        nums[y] = temp;
    }
}
