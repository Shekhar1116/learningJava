package leetcodeQUESTIONS;

import java.util.ArrayList;
import java.util.Arrays;

// PROBLEM NUMBER 350 :----

//https://leetcode.com/problems/intersection-of-two-arrays-ii/

public class problem350 {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 ={2, 2};
        System.out.println(Arrays.toString(intersect(nums1, nums2)));
        
    }
    static int[] intersect(int[] nums1, int[] nums2) {
     ArrayList<Integer> outputs = new ArrayList<>();

         for(int i = 0; i<nums1.length; i++){
            for(int j = 0; j<nums2.length; j++){
              
                  
                if(nums1[i]==nums2[j]){
                     outputs.add(nums1[i]);
                   
                    }
                
                } 

            }
         
         int arr[]=new int[outputs.size()];
         for(int i=0; i<arr.length; i++){
            arr[i] = outputs.get(i);
         }
         return arr ;
        }
    }


