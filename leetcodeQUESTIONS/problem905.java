package leetcodeQUESTIONS;

// PROBLEM NUMBER 905:---

//https://leetcode.com/problems/sort-array-by-parity/submissions/1646434761/

import java.util.Arrays;

public class problem905 {
    public static void main(String[] args) {
        int[] nums = {0};
        System.out.println(Arrays.toString(sortArrayByParity(nums)));
    }
    static int[] sortArrayByParity(int[] nums) {
        int start = 0;
        int end = 0;
        while(end<nums.length){
            if(nums[end] % 2 == 0){
                swap(nums, start, end);
               start++;
            }
            end++;
        }
        return nums;
    }
    static void swap(int[]nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
 