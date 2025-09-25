package leetcodeQUESTIONS;

// PROBLEM NUMBER 349:----

//https://leetcode.com/problems/intersection-of-two-arrays/description/

import java.util.ArrayList;
import java.util.Arrays;

public class problem349 {
    public static void main(String[] args) {
        int [] nums1 ={1,2,2,1};
        int[] nums2 = {1,1};
        System.out.println(Arrays.toString(intersection(nums1, nums2)));
        sorting(nums2);
        sorting(nums1);
        System.out.println(Arrays.toString(nums1));
        System.out.println(Arrays.toString(nums2));
        
       
    }
    static int[] intersection(int[] nums1, int[] nums2) {
        // sorting(nums1);
        // sorting(nums2);
        ArrayList<Integer> outputs = new ArrayList<>();

         for(int i = 0; i<nums1.length; i++){
            for(int j = 0; j<nums2.length; j++){
                
                  
                if(nums1[i]==nums2[j]){
                 
                    if(nums1[i]==nums2[j]){
                 outputs.add(nums1[i]);
                }
                continue;
                }    
            }
         }
         int arr[]=new int[outputs.size()];
         for(int i=0; i<arr.length; i++){
            arr[i] = outputs.get(i);
         }
         return arr ;

    }

    static void sorting(int[] nums){
        for(int i = 0; i<nums.length-1; i++){
            for(int j = i+1; j>0; j--){
                if(nums[j] < nums[j-1]){
                     swap(nums, j, j-1);
                }
               
            else{
                break;
            }
        }
        }
    }
    static void swap(int[] nums , int x, int y){
            int temp = nums[x];
            nums[x] = nums[y];
            nums[y] = temp;
    }
}
