package leetcodeQUESTIONS;

// PROBLEM NUMBER 189:----

// https://leetcode.com/problems/rotate-array/description/

import java.util.Arrays;

public class problem189 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k =3;
       
       rotateArray(nums, k);
    }
    static void rotateArray(int[] nums, int k){
        reverse(nums, 0, nums.length-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, nums.length-1);
        System.out.println(Arrays.toString(nums));
        
       
        // int start = 0;
        // int end = nums.length-1;
        // int[] arr = new int[nums.length];
        // while(start<=nums.length-1){
        //     arr[start]=nums[end];
        //     start++;
        //     end--;
        // }
        // int i = 0;
        
        // while(i<k){
        //     int temp = arr[i];
        //     arr[i]=arr[k-1];
        //     arr[k-1]=temp;
        //     i++;
        //     k--;
        // }
        // int x=k+1;
        // int z = nums.length-1;
        // while(x<nums.length){
        //     int y = arr[x];
        //     arr[x]=arr[z];
        //     arr[z]=y;
        //     x++;
        //     z--;
        // }
        // System.out.println(Arrays.toString(arr));

        
    }
    static void reverse(int[] nums, int left, int right){
        while(left<right){
            int temp = nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}
