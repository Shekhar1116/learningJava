package leetcodeQUESTIONS;

import java.util.Arrays;

public class problem1929 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1};
       System.out.println(Arrays.toString(getConcatenation(nums)));
        
    }
    static int[] getConcatenation(int[] nums) {
     
        int [] ans = new int[2*nums.length];
        for(int i = 0; i<nums.length; i++){
            ans[i] = nums[i];
        }
        for(int i =0; i<nums.length; i++){
            ans[nums.length+i]=nums[i];
        }
       
        return ans;

    }

    
    }
