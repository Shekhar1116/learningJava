package practice;

import java.util.Arrays;

public class problem215 {
    public static void main(String[] args) {
        int[] nums = {5, 7, 8, 8, 2, 2, 9, 1};
        int k = 4;
        System.out.println(findKthLargest(nums, k));
       
    }
   static int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        int ans = nums[nums.length-k];
        return ans;
    }
}
